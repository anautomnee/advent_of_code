#!/bin/bash

DAY=$1
TASK=$2

if [[ -z "$DAY" || -z "$TASK" ]]; then
    echo "Usage: ./run.sh <day> <task>"
    exit 1
fi

DIR="adventOfCode26/day${DAY}"
SOURCE="${DIR}/Task${TASK}.kt"
JAR="${DIR}/Task${TASK}.jar"
UTILS="adventOfCode26/Utils.kt"

if [[ ! -f "$SOURCE" ]]; then
    echo "File not found: $SOURCE"
    exit 1
fi

kotlinc "$UTILS" "$SOURCE" -include-runtime -d "$JAR" &&
java -jar "$JAR"
