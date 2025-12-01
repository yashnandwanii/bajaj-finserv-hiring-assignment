#!/bin/bash

echo "=========================================="
echo "Bajaj Finserv Assignment Runner"
echo "=========================================="
echo ""

# Kill any existing Java processes
pkill -9 java 2>/dev/null
sleep 1

# Run the application
cd "$(dirname "$0")"
java -jar target/bajaj-finserv-assignment.jar

echo ""
echo "=========================================="
echo "Execution Complete"
echo "=========================================="
