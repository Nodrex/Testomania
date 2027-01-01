#!/usr/bin/env python3
"""Adds an "explanation" field to every question of driving_licence_tests.json.

Resumable: already downloaded explanations are kept, so it can be re-run after a failure.
Usage: python3 -I scripts/fetch_driving_licence_explanations.py
"""
import json
import time
import urllib.error
import urllib.request

PATH = "testomania/src/main/res/raw/driving_licence_tests.json"
URL = "https://api-my.sa.gov.ge/api/v1/DrivingLicenseExams/Description?examTicketId={}"

questions = json.load(open(PATH, encoding="utf-8"))
cache = {}  # examTicketId -> explanation, shared between questions of one ticket


def fetch(ticket_id):
    delay = 2
    for _ in range(6):
        try:
            with urllib.request.urlopen(URL.format(ticket_id), timeout=20) as r:
                return json.loads(r.read().decode())
        except urllib.error.HTTPError as e:
            if e.code == 500:  # the server has no explanation for this ticket, retrying is pointless
                return None
            time.sleep(delay)
            delay = min(delay * 2, 60)
        except Exception:
            time.sleep(delay)
            delay = min(delay * 2, 60)
    return None


def save():
    json.dump(questions, open(PATH, "w", encoding="utf-8"), ensure_ascii=False, indent=4)


for i, q in enumerate(questions, 1):
    if q.get("explanation"):
        continue
    tid = q["examTicketId"]
    if tid not in cache:
        cache[tid] = fetch(tid)
        time.sleep(0.2)
    q["explanation"] = cache[tid]
    if i % 50 == 0:
        save()
        print(f"{i}/{len(questions)}", flush=True)

save()
missing = [q["id"] for q in questions if not q.get("explanation")]
print("done, missing:", len(missing), missing[:20])
