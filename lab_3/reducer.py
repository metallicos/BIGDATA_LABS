#!/usr/bin/env python3
import sys

current_word = None
current_count = 0
word = None

# Input comes from STDIN (standard input)
for line in sys.stdin:
    # Remove any extra whitespace
    line = line.strip()

    # Parse the input we received from mapper.py
    try:
        word, count = line.split('\t', 1)
        count = int(count)
    except ValueError:
        # Skip any lines that aren't formatted properly
        continue

    # This logic works because Hadoop sorts the map output by key (the word) before sending it to the reducer
    if current_word == word:
        current_count += count
    else:
        if current_word:
            # Write the result to STDOUT
            print('%s\t%s' % (current_word, current_count))
        current_count = count
        current_word = word

# Make sure to output the last word if needed
if current_word == word:
    print('%s\t%s' % (current_word, current_count))