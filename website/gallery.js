const correctedGameplayImages = {
  "goose-patrol_2026-12-10_03-49-13-428.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-49-13-428.png",
  "goose-patrol_2026-12-10_03-49-23-243.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-49-23-243.png",
  "goose-patrol_2026-12-10_03-49-36-026.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-49-36-026.png",
  "goose-patrol_2026-12-10_03-50-00-934.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-50-00-934.png",
  "goose-patrol_2026-12-10_03-50-11-792.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-50-11-792.png",
  "goose-patrol_2026-12-10_03-50-15-984.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-50-15-984.png",
  "goose-patrol_2026-12-10_03-50-27-059.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-50-27-059.png",
  "goose-patrol_2026-12-10_03-50-35-623.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-50-35-623.png",
  "goose-patrol_2026-12-10_03-51-10-948.png": "assets/gameplay-corrected/v1.7.2-goose-patrol_2026-12-10_03-51-10-948.png"
};

// Shows every file the team has put in one docs folder (docs/architecture or docs/plan).
// The website build writes <folder>/files.json with the file names, so a new diagram or plan
// snapshot appears here as soon as it is merged into main; nobody has to edit this page.
// Pictures (svg, png, jpg) are shown on the page; any other file (pdf, docx, ...) gets a link.
function showGallery(folder, targetId) {
  const target = document.getElementById(targetId);
  const pictures = /\.(svg|png|jpe?g|gif|webp)$/i;

  fetch(folder + "/files.json")
    .then(response => response.ok ? response.json() : [])
    .catch(() => [])
    .then(files => {
      if (files.length === 0) {
        return; // keep the "nothing yet" message that is already in the page
      }
      target.textContent = "";
      const compactGameplay = targetId === "gameplay-gallery";

      if (compactGameplay) {
        const summary = document.querySelector(
          "#gameplay-gallery-toggle > summary"
        );
        if (summary) {
          summary.textContent =
            `View gameplay screenshots (${files.length})`;
        }
      }
      for (const name of files) {
        const originalPath = folder + "/" + encodeURIComponent(name);
        const path = compactGameplay &&
          correctedGameplayImages[name]
          ? correctedGameplayImages[name]
          : originalPath;
        const card = document.createElement("div");
        card.className = "card";

        const title = document.createElement("h3");
        title.textContent = name.replace(/\.[^.]+$/, "").replace(/[-_]+/g, " ");
        card.appendChild(title);

        const link = document.createElement("a");
        link.href = path;
        link.textContent = pictures.test(name) ? "Open full size" : "Open " + name;
        const line = document.createElement("p");
        line.appendChild(link);
        card.appendChild(line);

        if (pictures.test(name)) {
          const img = document.createElement("img");
          img.className = "figure";
          img.src = path;
          img.alt = title.textContent;
          img.loading = "lazy";
          if (compactGameplay) {
            const preview = document.createElement("a");
            preview.href = path;
            preview.target = "_blank";
            preview.rel = "noopener";
            preview.appendChild(img);
            card.appendChild(preview);
          } else {
            card.appendChild(img);
          }
        }
        target.appendChild(card);
      }
    });
}
