/* Sortable and filterable tables: a table inside <div class="sortable-table"> sorts by the column whose header is
 * clicked (numbers by their first value, empty cells last), and an <input class="table-filter"> placed before it
 * keeps only the rows containing its text. On a phone, where the rows are cards and the headers are not shown, a box
 * above the table sorts it (extra.css shows it there only). No dependency. */
(function () {
  // textContent, not innerText: a row the browser has not drawn yet (extra.css, on a phone) has no innerText.
  function sortKey(cell) {
    const text = cell.textContent.trim().replace(/(\d)[,\s](?=\d{3}(?!\d))/g, "$1");  // 1,250 is one number
    const number = text.match(/-?\d+(?:\.\d+)?/);
    if (number) return [0, parseFloat(number[0])];
    return text ? [1, text.toLowerCase()] : [2, ""];
  }

  function makeSortable(table) {
    const headers = table.querySelectorAll("thead th");
    headers.forEach(function (th, column) {
      th.classList.add("sortable-header");
      th.setAttribute("role", "button");
      th.tabIndex = 0;
      function sort(ascending) {
        if (typeof ascending !== "boolean") ascending = th.dataset.sort !== "asc";
        headers.forEach(function (h) { delete h.dataset.sort; });
        th.dataset.sort = ascending ? "asc" : "desc";
        const body = table.tBodies[0];
        const rows = Array.from(body.rows);
        rows.sort(function (a, b) {
          const x = sortKey(a.cells[column]), y = sortKey(b.cells[column]);
          if (x[0] !== y[0]) return x[0] - y[0];          // numbers, then text, then empty cells
          if (x[1] === y[1]) return 0;
          return (x[1] < y[1] ? -1 : 1) * (ascending ? 1 : -1);
        });
        rows.forEach(function (row) { body.appendChild(row); });
      }
      th.addEventListener("click", sort);
      th.sortTable = sort;
      th.addEventListener("keydown", function (e) {
        if (e.key === "Enter" || e.key === " ") { e.preventDefault(); sort(); }
      });
    });
  }

  function sortBox(table) {
    const label = document.createElement("label"), select = document.createElement("select");
    label.className = "table-sort";
    label.append("Sort by ", select);
    select.add(new Option("page order", ""));
    const rows = Array.from(table.tBodies[0].rows), headers = Array.from(table.tHead.rows[0].cells);
    headers.forEach(function (th, column) {
      const name = th.textContent.trim();
      const filled = rows.map(function (row) { return row.cells[column].textContent.trim(); }).filter(Boolean);
      const figures = filled.filter(function (text) { return /^[x+-]?\d/.test(text); }).length > filled.length / 2;
      select.add(new Option(figures ? name + ", lowest first" : name, column + " up"));
      if (figures) select.add(new Option(name + ", highest first", column + " down"));
    });
    select.addEventListener("change", function () {
      const choice = select.value.split(" ");
      if (choice[0]) headers[choice[0]].sortTable(choice[1] === "up");
      else rows.forEach(function (row) { table.tBodies[0].appendChild(row); });
    });
    table.closest(".sortable-table").before(label);
  }

  function init() {
    document.querySelectorAll(".sortable-table table").forEach(function (table) {
      if (table.dataset.sortable) return;
      table.dataset.sortable = "1";
      makeSortable(table);
      if ("cards" in table.dataset) sortBox(table);
    });
    document.querySelectorAll("input.table-filter").forEach(function (input) {
      if (input.dataset.bound) return;
      input.dataset.bound = "1";
      // Markdown wraps the input in a paragraph: look for the table after that paragraph.
      const start = input.parentElement && input.parentElement.tagName === "P" ? input.parentElement : input;
      let next = start.nextElementSibling;
      while (next && !next.querySelector("table")) next = next.nextElementSibling;
      if (!next) return;
      const table = next.querySelector("table");
      input.addEventListener("input", function () {
        const query = input.value.trim().toLowerCase();
        Array.from(table.tBodies[0].rows).forEach(function (row) {
          row.hidden = query !== "" && !row.textContent.toLowerCase().includes(query);
        });
      });
    });
  }

  // Material's instant navigation swaps pages without a reload: re-run on each page it shows.
  if (typeof document$ !== "undefined") document$.subscribe(init);
  else document.addEventListener("DOMContentLoaded", init);
})();
