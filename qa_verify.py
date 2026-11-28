#!/usr/bin/env python3
"""
Pre-delivery verification script for all 4 Murugesan Jodhidam HTML files and both sw.js files.
Checks duplicate IDs, HTML structural balance, v26.48 badges, service worker caches,
Main vs. Kai-Kanakku theme/logo isolation, and Master vs. Friend feature scoping.
"""
from html.parser import HTMLParser
from pathlib import Path
import sys

ROOT_MAIN = Path("/storage/emulated/0/AAPS4/Murugesan_Jodhidam_Web_Hosting/main_app")
ROOT_KAI = Path("/storage/emulated/0/AAPS4/Murugesan_KaiKanakku_Web_Hosting (1)/kaikanakku_app")

FILES = [
    ("mainFriend", ROOT_MAIN / "index.html", "main", "friend"),
    ("mainMaster", ROOT_MAIN / "master.html", "main", "master"),
    ("kaiFriend", ROOT_KAI / "index.html", "kai", "friend"),
    ("kaiMaster", ROOT_KAI / "master.html", "kai", "master"),
]

VOID_TAGS = {
    "area", "base", "br", "col", "embed", "hr", "img", "input",
    "link", "meta", "param", "source", "track", "wbr",
}


class AuditParser(HTMLParser):
    def __init__(self):
        super().__init__(convert_charrefs=False)
        self.stack = []
        self.errors = []
        self.ids = {}

    def handle_starttag(self, tag, attrs):
        t = tag.lower()
        for k, v in attrs:
            if k.lower() == "id" and v:
                self.ids[v] = self.ids.get(v, 0) + 1
        if t not in VOID_TAGS:
            self.stack.append((t, self.getpos()[0]))

    def handle_endtag(self, tag):
        t = tag.lower()
        if t in VOID_TAGS:
            return
        if not self.stack:
            self.errors.append(f"Unexpected </{t}> at line {self.getpos()[0]}")
            return
        for i in range(len(self.stack) - 1, -1, -1):
            if self.stack[i][0] == t:
                unclosed = self.stack[i + 1:]
                for ut, uline in unclosed:
                    self.errors.append(f"Unclosed <{ut}> opened at line {uline} before </{t}> at {self.getpos()[0]}")
                del self.stack[i:]
                return
        self.errors.append(f"Mismatched </{t}> at line {self.getpos()[0]}")


def audit():
    failed = False
    for name, path, suite, role in FILES:
        if not path.exists():
            print(f"[FAIL] {name}: missing {path}")
            failed = True
            continue
        text = path.read_text(encoding="utf-8")
        parser = AuditParser()
        parser.feed(text)
        parser.close()

        dups = [k for k, c in parser.ids.items() if c > 1]
        if dups or parser.errors or parser.stack:
            failed = True
            print(f"[FAIL] {name} ({path.name}): {len(dups)} duplicate IDs {dups[:10]}, {len(parser.errors)} tag errors {parser.errors[:10]}, stack={parser.stack[:10]}")
        else:
            print(f"[OK]   {name}: 0 duplicate IDs, 0 HTML tag balance errors")

        if "v26.48" not in text:
            failed = True
            print(f"[FAIL] {name}: missing v26.48 version string")

        if suite == "kai":
            for maroon in ("#2e050d", "#6b0f22", "#8b1c1c"):
                if maroon in text:
                    failed = True
                    print(f"[FAIL] {name}: Kai-Kanakku contains maroon leak {maroon}")
            if "data:image/jpeg;base64,/9j/4AAQSkZJRg" in text:
                failed = True
                print(f"[FAIL] {name}: Kai-Kanakku contains Main App base64 JPEG logo leak")

        if role == "friend":
            for master_only in ("mjNotebookPdfAuditScript", "auditTabContainer", "masterOtpTabContainer"):
                if master_only in text:
                    failed = True
                    print(f"[FAIL] {name}: Friend app contains Master-only identifier {master_only}")

    for sw_name, sw_path, expected_cache in [
        ("main sw.js", ROOT_MAIN / "sw.js", "murugesan-jodhidam-v26-48"),
        ("kai sw.js", ROOT_KAI / "sw.js", "murugesan-kaikanakku-v26-48"),
    ]:
        if not sw_path.exists() or expected_cache not in sw_path.read_text(encoding="utf-8"):
            failed = True
            print(f"[FAIL] {sw_name}: missing {expected_cache}")
        else:
            print(f"[OK]   {sw_name}: cache {expected_cache} verified")

    sys.exit(1 if failed else 0)


if __name__ == "__main__":
    audit()
