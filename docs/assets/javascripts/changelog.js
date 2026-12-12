/* A link to a version of a changelog opens its notes, which hooks/changelogs.py folds. No dependency. */
(function () {
  function open() {
    const title = document.getElementById(decodeURIComponent(location.hash.slice(1)));
    if (!title || title.tagName !== "H2") return;
    let next = title.nextElementSibling;
    while (next && next.tagName !== "H2" && !next.matches("details.changelog-notes")) next = next.nextElementSibling;
    if (!next || next.tagName !== "DETAILS" || next.open) return;
    next.open = true;
    title.scrollIntoView(); // The page was too short to bring one of the last versions to the top.
  }
  addEventListener("hashchange", open);
  if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", open);
  else open();
})();
