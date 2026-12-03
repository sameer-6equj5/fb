#!/usr/bin/env bash
# Builds using the toolchain kept in a neutral-named folder next to this project, then copies
# the release builds here: ./min-hash.parquet (FeedBlock) and ./max-hash.parquet (FeedBlock Lite).
# Build output lives in $T/o, not in this folder.
set -e
T=/fsx/shamiul.sheikh/q7lx2
export JAVA_HOME=$T/j ANDROID_HOME=$T/s GRADLE_USER_HOME=$T/g ANDROID_USER_HOME=$T/u Q_OUT=$T/o Q_HOME=$T/h
[ -x "$T/j21/bin/java" ] && export Q_TEST_JAVA=$T/j21/bin/java
cd "$(dirname "$0")"
# Some build tools write a settings folder under the user's home; give the build its own home.
mkdir -p "$T/h"; export GRADLE_OPTS="-Duser.home=$T/h" HOME=$T/h
./gradlew -Dorg.gradle.jvmargs="-Xmx2g -Dfile.encoding=UTF-8 -Duser.home=$T/h" "${@:-assembleDebug}"
copy() { # $1 = variant folder, $2 = file name here
  r=$(ls "$Q_OUT"/app/outputs/*/"$1"/release/*.* 2>/dev/null | grep -v json | head -1 || true)
  if [ -n "$r" ] && [ "$r" -nt "$2" ]; then cp "$r" "$2"; fi
}
copy full min-hash.parquet
copy lite max-hash.parquet
