#!/usr/bin/env python3
import sys

# Input comes from standard input (STDIN)
for line in sys.stdin:
    # Clean up any extra spaces at the start or end
    line = line.strip()
    
    # Break the line into individual words
    words = line.split()
    
    # Output each word with a count of 1, separated by tabs
    for word in words:
        # Send the results to standard output (STDOUT)
        print('%s\t%s' % (word, 1))