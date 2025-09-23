@echo off
set JAVA_HOME=C:\Users\16637\.jdks\corretto-17.0.14
set PATH=%JAVA_HOME%\bin;%PATH%
echo Using Java from: %JAVA_HOME%
java -version
mvn %*