#!/usr/bin/env sh

# Резервная копия скрипта запуска Gradle для Unix-систем
DIRNAME=`dirname "$0"`
if [ -z "$DIRNAME" ]; then
    DIRNAME="."
fi
exec "$DIRNAME/build.gradle" "$@"
