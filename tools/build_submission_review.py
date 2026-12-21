from pathlib import Path
import hashlib
import json
import subprocess
import tempfile
import zipfile

root = Path.cwd()

expected = (
    "52ce179086ccc859dff5ae16beabbccec5535a95706f91e7b6bd83f734b65546"
)

jar = root / "lwjgl3/build/libs/GoosePatrol-1.7.4.jar"

assert jar.is_file()
assert hashlib.sha256(jar.read_bytes()).hexdigest() == expected

destination = root / "build/submission-review/GoosePatrol-A2-REVIEW.zip"
destination.parent.mkdir(parents=True, exist_ok=True)

reports = ["Change2", "Impl2", "Test2", "Eval2", "CI2"]

with tempfile.TemporaryDirectory() as tmp:
    source_archive = Path(tmp) / "source.zip"

    subprocess.run(
        ["git", "archive", "--format=zip",
         "-o", str(source_archive), "HEAD"],
        check=True
    )

    with zipfile.ZipFile(
        destination, "w", zipfile.ZIP_DEFLATED
    ) as z:
        z.writestr(
            "REVIEW-ONLY.txt",
            "NOT FOR SUBMISSION.\n"
            "Evaluation, licensing, team approval and final "
            "acceptance remain outstanding.\n"
        )

        z.writestr(
            "url2.txt",
            "https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/\n"
        )

        for name in reports:
            p = root / "docs/report-previews" / f"{name}-preview.pdf"
            assert p.is_file(), name
            z.write(p, f"{name}-preview.pdf")

        z.write(jar, jar.name)

        with zipfile.ZipFile(source_archive) as src:
            for item in src.infolist():
                if not item.is_dir():
                    z.writestr(
                        "source/" + item.filename,
                        src.read(item.filename)
                    )

with zipfile.ZipFile(destination) as z:
    assert z.testzip() is None

    names = set(z.namelist())

    for name in reports:
        assert f"{name}-preview.pdf" in names

    assert "url2.txt" in names
    assert jar.name in names
    assert "source/gradlew" in names
    assert "source/build.gradle" in names
    assert any(n.startswith("source/core/src/") for n in names)
    assert any(n.startswith("source/assets/") for n in names)

    assert hashlib.sha256(z.read(jar.name)).hexdigest() == expected

    print("Archive entries:", len(names))

print("Review archive:", destination)
print("Size:", destination.stat().st_size)
print("Archive integrity: PASS")
print("Submission approval: PENDING")
