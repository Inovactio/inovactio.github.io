/* A fruit list's search box and filters, above its grids of cards (built by hooks/fruit_pages.py). The kinds of fruit
 * are the page's own sections. Without this script the page shows every fruit. No dependency. */
(function () {
  function init() {
    const grids = Array.from(document.querySelectorAll(".fruit-grid"));
    if (!grids.length || document.querySelector(".fruit-finder")) return;
    const sections = grids.map(function (grid) {
      let heading = grid.previousElementSibling;
      while (heading && heading.tagName !== "H2") heading = heading.previousElementSibling;
      return { grid: grid, heading: heading, kind: heading.firstChild.textContent };
    });
    const chosen = { kind: "", box: "" };

    const finder = document.createElement("div");
    finder.className = "fruit-finder";
    const input = document.createElement("input");
    input.type = "search";
    input.className = "table-filter";
    input.placeholder = "Find a fruit, a theme or an ability";
    input.setAttribute("aria-label", input.placeholder);
    finder.appendChild(input);

    function choices(key, label, names) {
      const group = document.createElement("div");
      group.setAttribute("role", "group");
      group.setAttribute("aria-label", label);
      names.forEach(function (name) {
        const button = document.createElement("button");
        button.type = "button";
        button.textContent = name;
        button.setAttribute("aria-pressed", "false");
        button.addEventListener("click", function () {
          chosen[key] = chosen[key] === name ? "" : name;
          group.querySelectorAll("button").forEach(function (b) {
            b.setAttribute("aria-pressed", String(b.textContent === chosen[key]));
          });
          apply();
        });
        group.appendChild(button);
      });
      finder.appendChild(group);
    }
    choices("kind", "Kind of fruit", sections.map(function (s) { return s.kind; }));
    choices("box", "Devil Fruit box", ["Wooden box", "Iron box", "Golden box"]);

    const count = document.createElement("p");
    count.setAttribute("role", "status");
    finder.appendChild(count);

    function apply() {
      const query = input.value.trim().toLowerCase();
      let total = 0;
      sections.forEach(function (section) {
        let shown = 0;
        Array.from(section.grid.children).forEach(function (card) {
          const abilities = card.dataset.abilities.split("|");
          const found = query ? abilities.filter(function (a) { return a.toLowerCase().includes(query); }) : [];
          const visible = (!chosen.kind || chosen.kind === section.kind) && (!chosen.box || chosen.box === card.dataset.box + " box")
            && (!query || found.length > 0 || card.querySelector("span").firstChild.textContent.toLowerCase().includes(query)
              || card.querySelector("small").textContent.split(" · ").slice(0, -1).join().toLowerCase().includes(query));
          card.hidden = !visible;
          if (visible) shown++;
          // says which ability answers the search
          let hit = card.querySelector("em");
          if (!hit) card.querySelector("span").appendChild(hit = document.createElement("em"));
          hit.textContent = found.slice(0, 3).join(", ");
        });
        section.grid.hidden = section.heading.hidden = shown === 0;
        total += shown;
      });
      count.textContent = query || chosen.kind || chosen.box ? total + (total === 1 ? " fruit" : " fruits") : "";
    }
    input.addEventListener("input", apply);
    sections[0].heading.before(finder);
  }

  if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", init);
  else init();
})();
