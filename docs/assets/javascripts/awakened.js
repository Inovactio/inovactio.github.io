/* Normal / Awakened switch of a fruit page (Missing Missing no Mi). The page holds both texts: .awk-n (normal) and
 * .awk-a (awakened) for an ability the awakening changes, .awk-only for an awakening technique. Without this script
 * the CSS shows the normal text and the awakening techniques stay readable below. The choice is kept from page to
 * page in localStorage when the browser allows it. No dependency. */
(function () {
  var KEY = "inovactio-awakened";
  var root = document.documentElement;

  function load() {
    try { return window.localStorage.getItem(KEY) === "1"; } catch (e) { return false; }
  }

  function save(on) {
    try { window.localStorage.setItem(KEY, on ? "1" : "0"); } catch (e) { /* private mode: the choice lasts this page */ }
  }

  function apply(on, buttons) {
    root.classList.toggle("awk-on", on);
    buttons.forEach(function (b) { b.setAttribute("aria-pressed", String((b.dataset.awk === "1") === on)); });
    // the page's 3D models follow (model-viewer.js)
    document.dispatchEvent(new CustomEvent("inovactio-awakened", { detail: on }));
  }

  function hiddenTarget() {
    var id = decodeURIComponent(window.location.hash.slice(1));
    var el = id && document.getElementById(id);
    return !!(el && el.closest(".awk-only, .awk-a"));
  }

  function init() {
    var marks = document.querySelectorAll(".awk-n, .awk-a, .awk-only");
    if (!marks.length) return;
    root.classList.add("awk-js");

    // the table of contents loses the awakening techniques in normal mode
    document.querySelectorAll(".awk-only [id]").forEach(function (h) {
      document.querySelectorAll('.md-nav a[href="#' + h.id + '"]').forEach(function (a) {
        a.closest("li").classList.add("awk-toc");
      });
    });

    var bar = document.createElement("div");
    bar.className = "awk-switch";
    bar.setAttribute("role", "group");
    bar.setAttribute("aria-label", "Show the fruit");
    var buttons = [["0", "Normal"], ["1", "Awakened"]].map(function (pair) {
      var b = document.createElement("button");
      b.type = "button";
      b.dataset.awk = pair[0];
      b.textContent = pair[1];
      b.addEventListener("click", function () {
        var on = pair[0] === "1";
        save(on);
        apply(on, buttons);
      });
      bar.appendChild(b);
      return b;
    });
    var title = document.querySelector(".md-content h1");
    // outside the head of the page: it stays in sight while the page scrolls
    if (title) (document.querySelector(".fruit-head") || title).insertAdjacentElement("afterend", bar);

    apply(load() || hiddenTarget(), buttons);
    // a link to an awakening technique opens the awakened page
    window.addEventListener("hashchange", function () {
      if (hiddenTarget() && !root.classList.contains("awk-on")) {
        apply(true, buttons);
        var el = document.getElementById(decodeURIComponent(window.location.hash.slice(1)));
        if (el) el.scrollIntoView();
      }
    });
  }

  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", init);
  } else {
    init();
  }
})();
