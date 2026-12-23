/* The home page's search: every Devil Fruit and technique of the four fruit mods, from assets/fruits.json (written by
 * hooks/fruit_pages.py), read when the box is first used. Without this script the page links to the fruit lists. No
 * dependency. */
(function () {
  const SHOWN = 9;

  function plain(text) {
    return text.normalize("NFD").replace(/[\u0300-\u036f]/g, "").toLowerCase();
  }

  // Best first: the name begins with the words, holds them, then the theme, then a technique.
  function rank(fruit, query) {
    const name = plain(fruit.name);
    if (name.startsWith(query)) return { order: 0 };
    if (name.includes(query)) return { order: 1 };
    if (plain(fruit.theme).includes(query)) return { order: 2 };
    const ability = fruit.abilities.find(function (a) { return plain(a).includes(query); });
    return ability ? { order: 3, ability: ability } : null;
  }

  function init() {
    const home = document.querySelector(".home-search");
    if (!home) return;
    const input = document.createElement("input");
    input.type = "search";
    input.placeholder = "Find a Devil Fruit or a technique";
    input.setAttribute("aria-label", input.placeholder);
    input.autocomplete = "off";
    const status = document.createElement("p");
    status.setAttribute("role", "status");
    const list = document.createElement("ul");
    list.hidden = true;
    home.prepend(input, status, list);

    let fruits = null;
    function load() {
      if (!fruits) {
        fruits = fetch("assets/fruits.json").then(function (answer) { return answer.json(); });
        fruits.catch(function () { fruits = null; });
      }
      return fruits;
    }

    function result(found) {
      const item = document.createElement("li");
      const link = document.createElement("a");
      link.href = found.fruit.url;
      const icon = document.createElement("img");
      icon.src = found.fruit.icon;
      icon.alt = "";
      const text = document.createElement("span");
      const name = document.createElement("strong");
      name.textContent = found.fruit.name;
      const detail = document.createElement("small");
      detail.textContent = [found.ability || found.fruit.theme, found.fruit.mod].filter(Boolean).join(" · ");
      text.append(name, " ", detail);
      link.append(icon, text);
      item.append(link);
      return item;
    }

    async function search() {
      const query = plain(input.value.trim());
      if (query.length < 2) {
        list.hidden = true;
        status.textContent = "";
        return;
      }
      let all;
      try {
        all = await load();
      } catch (error) {
        status.textContent = "The list of fruits could not be read. The site's own search, at the top, still works.";
        return;
      }
      if (query !== plain(input.value.trim())) return;
      const found = all.map(function (fruit) { return Object.assign({ fruit: fruit }, rank(fruit, query)); })
        .filter(function (f) { return "order" in f; })
        .sort(function (a, b) { return a.order - b.order; });
      list.replaceChildren.apply(list, found.slice(0, SHOWN).map(result));
      list.hidden = !found.length;
      const whole = document.createElement("a");
      whole.href = "?q=" + encodeURIComponent(input.value.trim());
      whole.textContent = "Search the whole site";
      status.replaceChildren(
        found.length ? found.length + (found.length === 1 ? " fruit. " : " fruits. ") + (found.length > SHOWN ? "The first " + SHOWN + " are here. " : "")
          : "No fruit or technique by that name. ", whole);
    }

    input.addEventListener("focus", function () { load().catch(function () {}); }, { once: true });
    input.addEventListener("input", search);
    input.addEventListener("keydown", function (event) {
      const first = list.querySelector("a");
      if (list.hidden || !first) return;
      if (event.key === "Enter") first.click();
      if (event.key === "ArrowDown") {
        event.preventDefault();
        first.focus();
      }
    });
    list.addEventListener("keydown", function (event) {
      if (event.key !== "ArrowDown" && event.key !== "ArrowUp") return;
      event.preventDefault();
      const links = Array.from(list.querySelectorAll("a"));
      const next = links.indexOf(document.activeElement) + (event.key === "ArrowDown" ? 1 : -1);
      (next < 0 ? input : links[Math.min(next, links.length - 1)]).focus();
    });
    if (input.value) search();
  }

  if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", init);
  else init();
})();
