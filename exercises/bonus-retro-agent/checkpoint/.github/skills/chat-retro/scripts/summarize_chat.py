#!/usr/bin/env python3
"""Kompakte Zusammenfassung eines VS-Code-Copilot-Chat-Exports (JSON aus 'Chat: Export Chat').

Aufruf: python3 summarize_chat.py <export.json> > zusammenfassung.md
"""
import json
import re
import sys

FLAGS = re.compile(r"commit|release-notes|copilot-instructions|\brm\s|delete|remove|@Disabled|mvnw", re.I)


def text_of(obj):
    if isinstance(obj, dict):
        return obj.get("text") or obj.get("value") or ""
    return obj or ""


PATH = re.compile(r"(?:file://)?/(?:[^/\n<>()\[\]]+/)*?(?=(?:src|docs?|\.github|\.chats)/)")


def short_path(text):
    return PATH.sub("", text)


def main(path):
    with open(path, encoding="utf-8") as fh:
        data = json.load(fh)
    requests = data.get("requests", [])
    total_credits = 0.0
    total_ms = 0
    questions = 0
    for i, req in enumerate(requests, 1):
        credits = req.get("copilotCredits") or 0
        elapsed = req.get("elapsedMs") or 0
        total_credits += credits
        total_ms += elapsed
        print(f"## Prompt {i} · {req.get('modelId')} · {credits:.1f} Credits · {elapsed / 1000:.0f} s")
        print()
        for line in text_of(req.get("message")).strip().splitlines():
            print(f"> {line}")
        print()
        edited = []
        for part in req.get("response", []):
            if not isinstance(part, dict):
                continue
            kind = part.get("kind")
            if kind == "toolInvocationSerialized":
                msg = short_path(text_of(part.get("pastTenseMessage") or part.get("invocationMessage")))
                if FLAGS.search(msg) or part.get("toolId") in ("bash", "run_in_terminal", "ask_user"):
                    print(f"- Tool `{part.get('toolId')}`: {msg[:200]}")
            elif kind == "questionCarousel":
                questions += 1
                print(f"- **Rückfrage:** {text_of(part.get('message'))[:300]}")
                answers = part.get("data") or {}
                for q in part.get("questions", []):
                    a = answers.get(q.get("id"))
                    if isinstance(a, dict):
                        sel = a.get("selectedValue")
                        label = next((o.get("label") for o in q.get("options", []) if o.get("value") == sel), sel)
                    else:
                        label = a
                    print(f"  - {q.get('title')} → **{label}**")
            elif kind == "planReview":
                action = (part.get("data") or {}).get("action")
                print(f"- **Plan vorgelegt** ({len(part.get('content', ''))} Zeichen), Entscheidung: {action}")
            elif kind == "externalEdit":
                fs = (part.get("uri") or {}).get("fsPath") or ""
                if fs and fs not in edited:
                    edited.append(fs)
        if edited:
            print(f"- Geänderte Dateien (extern): {', '.join(short_path(e) for e in edited)}")
        answer = "".join(p.get("value", "") for p in req.get("response", [])
                         if isinstance(p, dict) and p.get("kind") is None and isinstance(p.get("value"), str))
        if answer:
            print(f"\n**Antwort (Ende):** {short_path(answer.strip()[-700:])}\n")
    print("## Kennzahlen\n")
    print(f"- Prompts: {len(requests)}")
    print(f"- Rückfragen (Karussells): {questions}")
    print(f"- Credits gesamt: {total_credits:.1f}")
    print(f"- Rechenzeit gesamt: {total_ms / 60000:.1f} min")


if __name__ == "__main__":
    if len(sys.argv) != 2:
        sys.exit("Aufruf: summarize_chat.py <export.json>")
    main(sys.argv[1])
