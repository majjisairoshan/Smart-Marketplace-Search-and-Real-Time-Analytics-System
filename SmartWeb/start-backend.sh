#!/bin/bash
export JAVA_HOME=${JAVA_HOME:-/usr/lib/jvm/java-17-openjdk-amd64}
cd "$(dirname "$0")/backend"
if [ ! -f target/smartweb-backend-1.0.0.jar ]; then
  echo "Building backend..."
  /tmp/apache-maven-3.9.6/bin/mvn -q package -DskipTests
fi
echo "Starting SmartWeb backend on http://localhost:8080"
java -jar target/smartweb-backend-1.0.0.jar
