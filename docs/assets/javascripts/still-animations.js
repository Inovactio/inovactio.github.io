/* For a reader whose system asks for less motion: an ability's animation stays on its first picture, a button, until
 * it is pressed. Without this script it plays. No dependency. */
(function () {
  if (!window.matchMedia || !window.matchMedia("(prefers-reduced-motion: reduce)").matches) return;

  function freeze(img) {
    var still = document.createElement("canvas");
    still.width = img.naturalWidth;
    still.height = img.naturalHeight;
    still.getContext("2d").drawImage(img, 0, 0);
    var button = document.createElement("button");
    button.type = "button";
    button.className = "still-animation";
    button.setAttribute("aria-label", "Play the animation: " + img.alt);
    button.appendChild(still);
    button.addEventListener("click", function () { button.replaceWith(img); });
    img.replaceWith(button);
  }

  function init() {
    document.querySelectorAll('.ability-media img[src*="/animations/"]').forEach(function (img) {
      if (img.complete && img.naturalWidth) freeze(img);
      else img.addEventListener("load", function () { freeze(img); }, { once: true });
    });
  }

  if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", init);
  else init();
})();
