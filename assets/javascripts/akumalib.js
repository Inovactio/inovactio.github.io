/* AkumaLib's pages only (overrides/main.html loads it there): the filters of the class list, of the guide and of the settings, an import
 * line copied by a click, the search box's own words, the parts that moved to another page. No dependency. */
(function () {
  // a part of a page that moved: its old address, kept by links from elsewhere
  const moved = document.getElementById("akl-moved");
  if (moved && location.hash) {
    const there = JSON.parse(moved.textContent)[location.hash.slice(1)];
    if (there) { location.replace(there); if (there[0] !== "#") return; }
  }

  // every word typed must begin a word: "wall" is not in "swallow", "grabs" finds "GrabAbility"
  function searched(text) {
    return (text + " " + text.replace(/([a-z])([A-Z])/g, "$1 $2")).toLowerCase();
  }
  function matcher(query) {
    const words = query.toLowerCase().split(/[^a-z0-9_]+/).filter(Boolean).map(function (word) {
      return new RegExp("(^|[^a-z0-9])" + (word.length > 3 ? word.replace(/s$/, "") : word));
    });
    return function (text) { return words.every(function (word) { return word.test(text); }); };
  }

  function classes(list) {
    const finder = document.querySelector('.akl-finder[data-for="akl-classes"]');
    const input = finder.querySelector("input"), count = finder.querySelector("[role=status]");
    const buttons = Array.from(finder.querySelectorAll("button"));
    const read = function (row) { return { row: row, name: row.id.toLowerCase(), text: searched(row.textContent) }; };
    const rows = Array.from(list.children).map(read);
    // the library's own, apart: they are searched too, and open when nothing else answers
    const own = document.querySelector(".akl-own"), theirs = Array.from(own.querySelectorAll("li")).map(read);
    function apply() {
      const query = input.value.trim().toLowerCase(), fits = matcher(query);
      const pressed = buttons.filter(function (b) { return b.getAttribute("aria-pressed") === "true"; });
      let shown = [], apart = 0;
      rows.forEach(function (r) {
        const ok = fits(r.text) && pressed.every(function (b) {
          if (b.dataset.theme) return r.row.dataset.theme === b.dataset.theme;
          if (b.dataset.line) return r.row.dataset.lines.split(" ").includes(b.dataset.line);
          return true;
        });
        r.row.hidden = !ok;
        if (ok) shown.push(r);
      });
      theirs.forEach(function (r) { r.row.hidden = !fits(r.text); if (!r.row.hidden) apart++; });
      own.hidden = !apart;
      own.open = Boolean(query) && !shown.length;
      // the name first, then the alphabet
      const rank = function (r) { return query && r.name.includes(query) ? 0 : 1; };
      if (query) shown = shown.map(function (r, i) { return [rank(r), i, r]; }).sort(function (a, b) { return a[0] - b[0] || a[1] - b[1]; }).map(function (x) { return x[2]; });
      (query ? shown : rows).forEach(function (r) { list.appendChild(r.row); });
      count.textContent = shown.length + (shown.length === 1 ? " class" : " classes") + (query && apart ? ", and " + apart + " of AkumaLib's own, below" : "");
    }
    buttons.forEach(function (button) {
      button.addEventListener("click", function () {
        const on = button.getAttribute("aria-pressed") !== "true";
        if (button.dataset.theme) buttons.forEach(function (b) { if (b.dataset.theme) b.setAttribute("aria-pressed", "false"); });
        button.setAttribute("aria-pressed", String(on));
        apply();
      });
    });
    input.addEventListener("input", apply);
    apply();
    // opened on one class, from the search
    function open() {
      const row = document.getElementById(location.hash.slice(1));
      if (!row || row.parentNode !== list && !own.contains(row)) return;
      input.value = row.id;
      apply();
      window.scrollTo(0, 0);
    }
    window.addEventListener("hashchange", open);
    open();
  }

  function guide(place) {
    const article = place.closest("article");
    article.classList.add("akl-guide");
    const finder = document.createElement("div");
    finder.className = "akl-finder";
    finder.innerHTML = '<input type="search" class="akl-find" placeholder="dash, wall, NPC, giant…" aria-label="Find a need"><p role="status"></p>';
    place.replaceWith(finder);
    const input = finder.querySelector("input"), count = finder.querySelector("p");
    const parts = Array.from(article.querySelectorAll("h2")).map(function (title) {
      let next = title.nextElementSibling;
      while (next && !next.querySelector("table")) next = next.nextElementSibling;
      return { title: title, block: next, words: searched(title.textContent),
        rows: Array.from(next.querySelectorAll("tbody tr")).map(function (row) { return { row: row, words: searched(row.textContent) }; }) };
    });
    input.addEventListener("input", function () {
      const query = input.value.trim(), fits = matcher(query);
      let total = 0;
      parts.forEach(function (part) {
        const all = query && fits(part.words);
        let shown = 0;
        part.rows.forEach(function (r) { r.row.hidden = !(all || fits(r.words)); if (!r.row.hidden) shown++; });
        part.title.hidden = part.block.hidden = !shown;
        total += shown;
      });
      count.textContent = query ? (total ? total + (total === 1 ? " answer" : " answers") : "Nothing here. Try Every class, or the search at the top.") : "";
    });
  }

  // the settings: a list under each title, one box for them all
  function settings(finder) {
    finder.innerHTML = '<input type="search" class="akl-find" placeholder="fruit, Haki, reach, spawner…" aria-label="Find a setting"><p role="status"></p>';
    finder.closest("article").classList.add("akl-boxed");
    const input = finder.querySelector("input"), count = finder.querySelector("p");
    const parts = Array.from(document.querySelectorAll("ul.akl-settings")).map(function (list) {
      const above = [];
      for (let e = list.previousElementSibling; e && e !== finder; e = e.previousElementSibling) { above.push(e); if (e.tagName === "H2") break; }
      return { list: list, above: above, rows: Array.from(list.children).map(function (row) { return { row: row, words: searched(row.textContent) }; }) };
    });
    input.addEventListener("input", function () {
      const fits = matcher(input.value);
      let total = 0;
      parts.forEach(function (part) {
        let shown = 0;
        part.rows.forEach(function (r) { r.row.hidden = !fits(r.words); if (!r.row.hidden) shown++; });
        part.list.hidden = !shown;
        part.above.forEach(function (e) { e.hidden = !shown; });
        total += shown;
      });
      count.textContent = input.value.trim() ? total + (total === 1 ? " setting" : " settings") : "";
    });
  }

  function search() {
    const input = document.querySelector(".md-search__input"), output = document.querySelector(".md-search__output");
    if (!input || !output) return;
    input.placeholder = "Search AkumaLib";
    input.setAttribute("aria-label", "Search AkumaLib");
    const scope = document.createElement("div"), link = document.createElement("a");
    scope.className = "akl-search-scope";
    scope.append("AkumaLib's pages only. ", link);
    link.textContent = "Search every mod";
    const home = JSON.parse(document.getElementById("__config").textContent).base;
    function point() { link.href = new URL(home + "/", location.href) + (input.value ? "?q=" + encodeURIComponent(input.value) : ""); }
    input.addEventListener("input", point);
    point();
    output.prepend(scope);
    // the home page's box: Material opens the search from a label, without the cursor in it
    const box = document.querySelector(".akl-open-search");
    if (box) box.addEventListener("click", function (event) { event.preventDefault(); input.focus(); });
  }

  function init() {
    const list = document.getElementById("akl-classes");
    if (list) classes(list);
    const place = Array.from(document.querySelectorAll("article p")).find(function (p) { return p.textContent === "[finder]"; });
    if (place) guide(place);
    const box = document.querySelector('.akl-finder[data-for="akl-settings"]');
    if (box) settings(box);
    search();
    document.addEventListener("click", function (event) {
      const line = event.target.closest && event.target.closest(".akl-import");
      if (!line || !navigator.clipboard || String(getSelection())) return;
      navigator.clipboard.writeText(line.textContent).then(function () {
        line.classList.add("akl-copied");
        setTimeout(function () { line.classList.remove("akl-copied"); }, 1500);
      });
    });
  }

  if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", init);
  else init();
})();
