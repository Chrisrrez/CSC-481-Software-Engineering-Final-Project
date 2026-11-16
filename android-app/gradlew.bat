@echo off
setlocal
java -cp "%~dp0gradle\wrapper\healthalert-gradle-bootstrap.jar" GradleBootstrap %*
