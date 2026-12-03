#!/usr/bin/env python3
"""Checks every values-*/strings.xml against the English source: same names, same placeholders."""
import glob
import os
import re
import sys
import xml.etree.ElementTree as ET

NAME = sys.argv[1] if len(sys.argv) > 1 else "strings.xml"
RES = os.path.join(os.path.dirname(__file__), "..", "app", "src", "main", "res")
PH = re.compile(r"%\d+\$[0-9]*[sd]")


def load(path):
    root = ET.parse(path).getroot()
    out = {}
    for el in root:
        if el.get("translatable") == "false":
            continue
        name = el.get("name")
        if el.tag == "string":
            out[name] = ("string", sorted(PH.findall("".join(el.itertext()))))
        elif el.tag == "plurals":
            items = {i.get("quantity"): sorted(PH.findall("".join(i.itertext()))) for i in el}
            out[name] = ("plurals", items)
    return out


base = load(os.path.join(RES, "values", NAME))
problems = 0
files = sorted(glob.glob(os.path.join(RES, "values-*", NAME)))
for f in files:
    lang = os.path.basename(os.path.dirname(f))
    try:
        tr = load(f)
    except ET.ParseError as e:
        print(f"{lang}: XML error {e}")
        problems += 1
        continue
    missing = set(base) - set(tr)
    extra = set(tr) - set(base)
    bad_ph = [n for n in base if n in tr and base[n][0] == "string" and base[n][1] != tr[n][1]]
    bad_pl = [n for n in base if n in tr and base[n][0] == "plurals" and "other" not in tr[n][1]]
    issues = []
    if missing: issues.append(f"missing {sorted(missing)}")
    if extra: issues.append(f"extra {sorted(extra)}")
    if bad_ph: issues.append(f"placeholders differ in {bad_ph}")
    if bad_pl: issues.append(f"plurals without 'other' in {bad_pl}")
    if issues:
        problems += 1
        print(f"{lang}: " + "; ".join(issues))
print(f"{len(files)} languages checked, {problems} with problems")
sys.exit(1 if problems else 0)
