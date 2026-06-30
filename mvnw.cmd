@REM Maven launcher for RESTAURANT on Windows.
@REM It uses the installed Maven when available and starts the backend module.
@ECHO OFF
SETLOCAL
SET "ROOT=%~dp0"

WHERE mvn >NUL 2>NUL
IF ERRORLEVEL 1 (
  ECHO [ERROR] Maven no esta instalado o no se encuentra en PATH.
  ECHO Instale Maven 3.9+ o agregue su carpeta bin al PATH.
  EXIT /B 1
)

IF "%~1"=="" (
  CALL mvn -f "%ROOT%backend\pom.xml" spring-boot:run
) ELSE (
  CALL mvn -f "%ROOT%backend\pom.xml" %*
)
EXIT /B %ERRORLEVEL%
