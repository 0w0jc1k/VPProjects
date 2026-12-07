@echo off
rem Kompiluje i uruchamia program testowy (Zadanie 4). Wymaga zainstalowanego JDK (javac, java).
chcp 65001 >nul
if exist out rmdir /s /q out
javac -encoding UTF-8 -d out src\Kontroler\*.java src\Model\*.java src\UrzadzeniaKasy\*.java
if errorlevel 1 (
  echo BLAD KOMPILACJI
  exit /b 1
)
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out Kontroler.SystemZarzadzaniaMultikinem
