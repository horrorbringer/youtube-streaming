#!/bin/bash
# Simple script to compile and run the StreamApp

# Ensure build directory exists
mkdir -p build/classes

# Compile (including all subdirectories)
echo "Compiling..."
javac -d build/classes -sourcepath src src/youtubestreaming/YoutubeStreaming.java

# Check if compilation succeeded
if [ $? -eq 0 ]; then
    echo "Starting Application..."
    # Run
    java -cp build/classes youtubestreaming.YoutubeStreaming
else
    echo "Compilation failed."
fi
