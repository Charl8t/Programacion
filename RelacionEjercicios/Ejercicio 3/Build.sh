#!/bin/sh
# Compila el proyecto 1, crea el .jar, lo copia al proyecto 2 y lo ejecuta
cd "$(dirname "$0")"

# --- PROYECTO 1: compilar entidades y generar Entidades.jar ---
javac -d proyecto1_entidades/build proyecto1_entidades/src/entidades/*.java
jar cf Entidades.jar -C proyecto1_entidades/build .

# --- PROYECTO 2: usar el jar  ---
cp Entidades.jar proyecto2_relaciones/lib/
javac -cp proyecto2_relaciones/lib/Entidades.jar -d proyecto2_relaciones/build proyecto2_relaciones/src/*.java
java -cp proyecto2_relaciones/build;proyecto2_relaciones/lib/Entidades.jar Prueba