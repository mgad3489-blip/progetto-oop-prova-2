@echo off
echo Compilazione in corso...
javac -d build/classes src/main/java/it/unibo/towerdefense/commons/*.java src/main/java/it/unibo/towerdefense/model/*.java src/main/java/it/unibo/towerdefense/view/*.java src/main/java/it/unibo/towerdefense/controller/*.java src/main/java/it/unibo/towerdefense/application/*.java
if %errorlevel% neq 0 (
    echo Errore durante la compilazione!
    pause
    exit /b 1
)
echo Compilazione completata. Avvio del gioco...
java -cp build/classes it.unibo.towerdefense.application.TowerDefense
pause