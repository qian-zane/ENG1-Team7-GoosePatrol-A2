// Lightweight website demonstration; separate from the Java game.
(() => {
  "use strict";

  let fed = 0;
  let discovered = false;

  const get = id => document.getElementById(id);
  const goose = get("mini-goose");
  const feed = get("feed-button");
  const reset = get("reset-button");
  const duck = get("secret-duck");

  function render() {
    get("fed-count").textContent = `${fed}/5`;
    get("mini-score").textContent = String(fed * 50);
    get("mini-progress").value = fed;

    feed.disabled = fed === 5;
    goose.disabled = fed === 5;
    goose.textContent = fed === 5 ? "💚" : "🪿";

    get("mini-message").textContent = fed === 5
      ? "Achievement unlocked: Goose Whisperer!"
      : fed === 0
        ? "The geese are waiting for you."
        : "Honk! Another happy goose.";
  }

  function feedGoose() {
    if (fed >= 5) return;
    fed += 1;
    render();

    if (goose.animate &&
        !window.matchMedia("(prefers-reduced-motion: reduce)").matches) {
      goose.animate([
        { transform: "translateY(0)" },
        { transform: "translateY(-9px)" },
        { transform: "translateY(0)" }
      ], { duration: 250 });
    }
  }

  feed.addEventListener("click", feedGoose);
  goose.addEventListener("click", feedGoose);

  reset.addEventListener("click", () => {
    fed = 0;
    render();
    feed.focus();
  });

  duck.addEventListener("click", () => {
    if (discovered) return;
    discovered = true;
    get("duck-message").textContent =
      " Secret Duck discovered! Achievement unlocked.";
    duck.textContent = "🏆";
  });

  document.querySelectorAll("[data-tip]").forEach(button => {
    const showTip = () => {
      get("item-description").textContent = button.dataset.tip;
    };

    button.addEventListener("click", showTip);
    button.addEventListener("mouseenter", showTip);
    button.addEventListener("focus", showTip);
  });

  reset.disabled = false;
  duck.disabled = false;
  render();
})();
