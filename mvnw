#!/usr/bin/env sh
if [ -x ./mvnw.cmd ]; then
  ./mvnw.cmd "$@"
  exit $?
fi
mvn "$@"
