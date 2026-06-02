#!/bin/sh
set -e
BASEDIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
WRAPPER_JAR="$BASEDIR/.mvn/wrapper/maven-wrapper.jar"
PROPS="$BASEDIR/.mvn/wrapper/maven-wrapper.properties"
JAVA_EXE="${JAVA_HOME:-}/bin/java"
if [ ! -x "$JAVA_EXE" ]; then
  JAVA_EXE="java"
fi
exec "$JAVA_EXE" -classpath "$WRAPPER_JAR" -Dmaven.multiModuleProjectDirectory="$BASEDIR" -Dmaven.wrapper.properties="$PROPS" org.apache.maven.wrapper.MavenWrapperMain "$@"
