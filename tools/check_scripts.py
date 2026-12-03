#!/usr/bin/env python3
"""Gross-error check for translations: wrong script, untranslated English, empty/broken text. Usage: check_scripts.py app/src/main/res (edit SCRIPT to choose locales)."""
import os, re, sys, unicodedata
import xml.etree.ElementTree as ET

RES = sys.argv[1]
FILES = ["strings", "strings_premium", "strings_extra", "strings_zen", "strings_stats",
         "strings_apps", "strings_guard", "strings_setup", "strings_ux"]
# expected script (unicodedata name prefix) per locale
SCRIPT = {
    "b+brx": "DEVANAGARI", "b+doi": "DEVANAGARI", "b+hne": "DEVANAGARI", "b+mai": "DEVANAGARI",
    "b+bho": "DEVANAGARI", "b+raj": "DEVANAGARI", "b+kok": "DEVANAGARI", "sa": "DEVANAGARI",
    "b+mni": ("BENGALI", "MEETEI"), "b+sat": "OL CHIKI", "ks": "ARABIC", "b+tcy": ("KANNADA", "TULU"),
    "b+trp": "LATIN", "yo": "LATIN", "ha": "LATIN",
}
PH = re.compile(r"%\d+\$[0-9]*[sd]|\\n|\\'|\\\"")


def texts(path):
    out = {}
    for el in ET.parse(path).getroot():
        if el.get("translatable") == "false":
            continue
        n = el.get("name")
        if el.tag == "string":
            out[n] = "".join(el.itertext())
        elif el.tag == "plurals":
            for i in el:
                out[f"{n}[{i.get('quantity')}]"] = "".join(i.itertext())
    return out


def letters(s):
    s = PH.sub("", s)
    return [c for c in s if c.isalpha()]


def script_of(c):
    try:
        return unicodedata.name(c)
    except ValueError:
        return "?"


BRANDS = re.compile(r"FeedBlock|YouTube|Instagram|TikTok|Facebook|Snapchat|Netflix|Telegram|WhatsApp|Google|Play|UPI|AdMob|Android|Reels?|Shorts|Monk|SMS|OK|PIN|UPSC|SSC|IBPS|Lite|Home|Explore|Spotlight|[A-Z][a-z]+[A-Z]\w*", re.I)

total = 0
for loc, want in SCRIPT.items():
    wants = want if isinstance(want, tuple) else (want,)
    issues = []
    n = 0
    for f in FILES:
        base = texts(os.path.join(RES, "values", f + ".xml"))
        tr = texts(os.path.join(RES, f"values-{loc}", f + ".xml"))
        for k, en in base.items():
            t = tr.get(k)
            if t is None:
                continue
            n += 1
            if not t.strip():
                issues.append(f"{f}:{k} EMPTY"); continue
            if "�" in t or "??" in t:
                issues.append(f"{f}:{k} BROKEN CHARS: {t[:60]}")
            L = letters(BRANDS.sub("", t))
            if len(letters(BRANDS.sub("", en))) < 4:
                continue  # very short / brand-only source
            if t.strip() == en.strip():
                issues.append(f"{f}:{k} SAME AS ENGLISH: {t[:60]}"); continue
            if not L:
                continue
            if "LATIN" in wants:
                # Latin-script langs: flag if it still reads like English (many English words)
                words = re.findall(r"[A-Za-z']+", BRANDS.sub("", t))
                enw = set(w.lower() for w in re.findall(r"[A-Za-z']+", en))
                if len(words) >= 4 and sum(w.lower() in enw for w in words) / len(words) > 0.6:
                    issues.append(f"{f}:{k} MOSTLY ENGLISH: {t[:70]}")
                foreign = [c for c in L if not script_of(c).startswith("LATIN")]
                if foreign:
                    issues.append(f"{f}:{k} NON-LATIN CHARS: {t[:60]}")
            else:
                good = sum(any(script_of(c).startswith(w) for w in wants) for c in L)
                if good / len(L) < 0.7:
                    issues.append(f"{f}:{k} WRONG SCRIPT ({good}/{len(L)}): {t[:60]}")
    total += len(issues)
    print(f"values-{loc}: {n} strings, {len(issues)} flagged")
    for i in issues[:15]:
        print("   ", i)
    if len(issues) > 15:
        print(f"    ... +{len(issues) - 15} more")
print("TOTAL flagged:", total)
