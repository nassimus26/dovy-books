#!/usr/bin/env python3
"""Summarise an access log: error counts and the slowest paths."""
import sys
from collections import Counter, defaultdict
from statistics import mean

def parse_line(line):
    parts = line.split()
    if len(parts) != 4:
        return None
    method, path, status, millis = parts
    try:
        return method, path, int(status), int(millis)
    except ValueError:
        return None

def main():
    if len(sys.argv) < 2:
        sys.exit("usage: logsum FILE [TOP]")
    top = int(sys.argv[2]) if len(sys.argv) > 2 else 3
    errors = Counter()
    times = defaultdict(list)
    total = malformed = 0
    with open(sys.argv[1]) as f:
        for line in f:
            if not line.strip():
                continue
            total += 1
            hit = parse_line(line)
            if hit is None:
                malformed += 1
                continue
            method, path, status, millis = hit
            if status >= 400:
                errors[status] += 1
            times[path].append(millis)
    print(f"{total} requests, {malformed} malformed")
    for status, n in sorted(errors.items()):
        print(f"  {status}: {n}")
    slowest = sorted(times.items(), key=lambda kv: mean(kv[1]), reverse=True)[:top]
    for path, ms in slowest:
        print(f"  {path:<12} avg {mean(ms):7.1f} ms over {len(ms)}")

if __name__ == "__main__":
    main()
