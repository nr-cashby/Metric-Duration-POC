#!/bin/bash

# Ensure curl is installed
if ! command -v curl &> /dev/null; then
    echo "curl could not be found. Please install it."
    exit 1
fi

echo "Starting heavy load generation... Press [CTRL+C] to stop."

# Infinite loop
while true; do
    # Generate a random duration between 10 and 4500
    DURATION=$(( (RANDOM % 4500) + 10 ))
    
    # Fire the request in the background to simulate concurrent high throughput
    curl -s -X POST "http://localhost:8080/simulate?duration=${DURATION}" > /dev/null &
    
    # Slight sleep to prevent your local OS from running out of ephemeral ports
    sleep 0.005 
done