#!/usr/bin/env python3
import os

def generate_report(root="ci-artifacts", output="ci-artifacts/index.html"):
    out = ["<html><head><title>Snapshot Diffs</title></head><body>"]
    out.append("<h1>Snapshot Test Results</h1>")

    for rootdir, _, files in os.walk(root):
        refs = [f for f in files if "reference" in f or "baseline" in f]
        for ref in refs:
            base = os.path.join(rootdir, ref)
            failed = (base.replace("reference", "failed")
                           .replace("baseline", "current"))
            diff = (base.replace("reference", "diff")
                         .replace("baseline", "diff"))
            name = os.path.splitext(ref)[0]

            out.append(f"<h2>{name}</h2>")
            out.append('<div style="display:flex;gap:20px">')
            for label, img in [("Baseline", base), ("Current", failed), ("Diff", diff)]:
                if os.path.exists(img):
                    rel = os.path.relpath(img, root)
                    out.append(f"<div><h3>{label}</h3><img src='{rel}'></div>")
            out.append("</div><hr>")

    out.append("</body></html>")
    os.makedirs(os.path.dirname(output), exist_ok=True)
    with open(output, "w") as f:
        f.write("\n".join(out))
    print(f"Snapshot report written to {output}")


if __name__ == "__main__":
    generate_report()
