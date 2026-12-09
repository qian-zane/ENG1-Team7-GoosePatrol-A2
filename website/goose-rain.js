(() => {
  "use strict";

  if (document.getElementById("goose-rain")) return;

  const script = document.currentScript;
  const asset = new URL("assets/goose.svg", script.src).href;

  const layer = document.createElement("div");
  layer.id = "goose-rain";
  layer.setAttribute("aria-hidden", "true");
  document.body.appendChild(layer);

  const toggle = document.createElement("button");
  toggle.id = "goose-toggle";
  toggle.type = "button";
  document.body.appendChild(toggle);

  const reduced = matchMedia("(prefers-reduced-motion: reduce)");
  const mobile = matchMedia("(max-width: 1200px)");

  function laneWidth() {
    const main = document.querySelector("main");
    if (!main) return 0;
    const rect = main.getBoundingClientRect();
    return Math.max(0, Math.min(
      rect.left, innerWidth - rect.right
    ) - 12);
  }
  const random = (a,b) => a + Math.random() * (b-a);

  let enabled = !reduced.matches;
  let timer;

  try {
    const saved = localStorage.getItem("goose-rain");
    if (saved !== null && !reduced.matches) {
      enabled = saved === "on";
    }
  } catch (_) {}

  function sparkle(x,y) {
    for (let i=0; i<7; i++) {
      const star = document.createElement("span");
      star.className = "goose-sparkle";
      star.textContent = i % 2 ? "✦" : "✧";
      star.style.left = `${x}px`;
      star.style.top = `${y}px`;
      const angle = i * Math.PI * 2 / 7;
      const distance = random(18,45);
      star.style.setProperty("--dx", `${Math.cos(angle)*distance}px`);
      star.style.setProperty("--dy", `${Math.sin(angle)*distance}px`);
      layer.appendChild(star);
      setTimeout(() => star.remove(), 650);
    }
  }

  function spawn(initial=false) {
    const limit = 24;
    const lane = laneWidth();
    if (mobile.matches || lane < 100) return;
    if (!enabled || document.hidden ||
        layer.querySelectorAll(".falling-goose").length >= limit) return;

    const goose = document.createElement("img");
    goose.className = "falling-goose";
    goose.src = asset;
    goose.alt = "";
    goose.draggable = false;

    const size = random(20, 36);
    const duration = random(10,19);

    const offset = random(45, lane - size - 20);
    const left = Math.random() < 0.5
      ? offset
      : innerWidth - offset - size;
    goose.style.left = `${left}px`;
    goose.style.setProperty("--size", `${size}px`);
    goose.style.setProperty("--duration", `${duration}s`);
    goose.style.setProperty("--angle", `${random(-25,25)}deg`);
    goose.style.setProperty("--drift", `${random(-12,12)}px`);

    if (initial) {
      goose.style.animationDelay = `${-random(0,duration*.9)}s`;
    }

    goose.addEventListener("animationend", () => goose.remove(), {once:true});

    layer.appendChild(goose);
  }

  // Keep navigation, buttons and other controls fully clickable.
  // Clicking a goose over ordinary page space removes it.
  document.addEventListener("click", event => {
    if (!enabled || event.target.closest(
      "a,button,input,select,textarea,label,summary"
    )) return;

    const geese = [...layer.querySelectorAll(".falling-goose")].reverse();

    for (const goose of geese) {
      const r = goose.getBoundingClientRect();
      if (event.clientX >= r.left && event.clientX <= r.right &&
          event.clientY >= r.top && event.clientY <= r.bottom) {
        goose.remove();
        sparkle(event.clientX,event.clientY);
        break;
      }
    }
  });


  document.addEventListener("pointermove", event => {
    for (const goose of layer.querySelectorAll(".falling-goose")) {
      const r = goose.getBoundingClientRect();
      const distance = Math.hypot(
        event.clientX - (r.left + r.width / 2),
        event.clientY - (r.top + r.height / 2)
      );
      goose.classList.toggle("near-pointer", distance < 45);
    }
  });

  function refresh() {
    clearInterval(timer);
    layer.replaceChildren();
    toggle.textContent = enabled ? "Goose rain: On" : "Goose rain: Off";
    toggle.setAttribute("aria-pressed",String(enabled));

    const available = !mobile.matches && laneWidth() >= 100;
    toggle.hidden = !available;

    if (enabled && !document.hidden && available) {
      for (let i=0;i<16;i++) spawn(true);
      timer = setInterval(spawn,350);
    }
  }

  toggle.addEventListener("click", () => {
    enabled = !enabled;
    try {
      localStorage.setItem("goose-rain",enabled?"on":"off");
    } catch (_) {}
    refresh();
  });

  document.addEventListener("visibilitychange",refresh);
  window.addEventListener("resize",refresh);

  reduced.addEventListener("change",event => {
    if (event.matches) {
      enabled=false;
      refresh();
    }
  });

  refresh();
})();
