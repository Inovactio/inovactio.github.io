#!/usr/bin/env bash
# Compiles the code the AkumaLib pages show, in both versions, with javac alone: no Gradle, no game, some ten seconds each.
# Usage: samples/akumalib/check.sh <a NeoForge 1.21.1 project built once> [output folder]
#   That project gives the game, build/moddev/artifacts/neoforge-*-merged.jar. The other jars come from the Gradle cache:
#   build the mod of akumalib/getting-started.md once in each version, with the build.gradle files beside this script.
#   A new file number there goes here too.
set -u
here=$(cd "$(dirname "$0")" && pwd)
build=${1:?a NeoForge 1.21.1 project built once}
out=${2:-$(mktemp -d)}
cache=${GRADLE_USER_HOME:-$HOME/.gradle}/caches
files=$cache/modules-2/files-2.1
forge=$cache/forge_gradle
win() { command -v cygpath > /dev/null && cygpath -w "$1" || echo "$1"; }
newest() { ls -t "$@" 2> /dev/null | grep -v -- -sources | head -1; }
lib() { newest "$files/$1"/*/*.jar; }
# only what the signatures of the two mods, the loaders and the game name
common="org.apache.commons/commons-lang3/3.14.0 com.google.code.findbugs/jsr305/3.0.2 org.joml/joml/1.10.5 org.slf4j/slf4j-api/2.0.9 com.google.guava/guava/32.1.2-jre org.jetbrains/annotations/24.1.0"

compile() {  # version, release, jars...
  local version=$1 release=$2 jars="" jar; shift 2
  for jar in "$@"; do
    [ -f "$jar" ] || { echo "$version: missing jar in: $*"; return 1; }
    jars="$jars${jars:+;}$(win "$jar")"
  done
  mkdir -p "$out/$version"
  find "$here/$version" -name '*.java' | while read -r f; do echo "\"$(win "$f" | sed 's/\\/\\\\/g')\""; done > "$out/$version.txt"
  "${JAVAC:-javac}" --release "$release" -proc:none -sourcepath "$(win "$here/$version")" -Xlint:-options -nowarn -encoding UTF-8 \
    -cp "$jars" -d "$(win "$out/$version")" "@$(win "$out/$version.txt")" > "$out/$version.log" 2>&1
  local code=$?  # -sourcepath: the NeoForge jar carries its sources, javac must not compile them
  grep -E "error:|^[0-9]+ error" "$out/$version.log" | head -20
  echo "$version: $([ $code = 0 ] && echo "compiles, $(find "$out/$version" -name '*.class' | wc -l) classes" || echo "DOES NOT COMPILE ($out/$version.log)")"
  return $code
}

code=0
compile 1.21.1 21 "$(lib curse.maven/akumalib-1678152/10830580)" "$(newest "$build"/build/moddev/artifacts/neoforge-*-merged.jar)" \
  "$(lib curse.maven/mine-mine-no-mi-78726/10414196)" "$(lib net.neoforged/bus/8.0.5)" "$(newest "$files"/net.neoforged/mergetool/*/*/*-api.jar)" "$(newest "$files"/net.fabricmc/sponge-mixin/*/*/*.jar)" "$(lib net.neoforged.fancymodloader/loader/4.0.45)" \
  "$(lib com.mojang/datafixerupper/8.0.16)" "$(lib com.mojang/authlib/6.0.54)" "$(lib com.mojang/brigadier/1.3.10)" $(for l in $common; do lib $l; done) || code=1
compile 1.20.1 17 "$(newest "$forge"/deobf_dependencies/curse/maven/akumalib-1678152/10137430_mapped_official_1.20.1/*.jar)" \
  "$(newest "$forge"/minecraft_user_repo/net/minecraftforge/forge/1.20.1-47.4.18_mapped_official_1.20.1/*-recomp.jar)" \
  "$(newest "$forge"/deobf_dependencies/curse/maven/mine-mine-no-mi-78726/9108443_mapped_official_1.20.1/*.jar)" \
  "$(lib net.minecraftforge/eventbus/6.2.33)" "$(newest "$files"/net.minecraftforge/mergetool/*/*/*-api.jar)" "$(newest "$files"/org.spongepowered/mixin/*/*/*.jar)" "$(lib net.minecraftforge/javafmllanguage/1.20.1-47.4.18)" \
  "$(lib net.minecraftforge/fmlcore/1.20.1-47.4.18)" "$(lib com.mojang/datafixerupper/6.0.8)" "$(lib com.mojang/brigadier/1.1.8)" $(for l in $common; do lib $l; done) || code=1
exit $code
