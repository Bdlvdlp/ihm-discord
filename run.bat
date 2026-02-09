@echo off
echo === Compilation du projet MessageApp ===

if not exist "bin" mkdir bin

javac -d bin -sourcepath src/main/java;src src/main/java/com/ubo/tp/message/MessageAppLauncher.java src/mock/MessageAppMock.java

if %ERRORLEVEL% NEQ 0 (
    echo Erreur de compilation !
    pause
    exit /b 1
)

echo === Copie des ressources ===
xcopy /E /Y /I src\main\resources\* bin\ >nul 2>&1

echo === Lancement de l'application ===
java -cp bin main.java.com.ubo.tp.message.MessageAppLauncher

pause
