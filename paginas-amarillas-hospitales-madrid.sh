#!/bin/bash
# Páginas Amarillas de los Hospitales de Madrid — lanzador Linux (Java)
# Uso: ./paginas-amarillas-hospitales-madrid.sh [--buscar movilidad | --listar | --probar ...]
set -e
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
export PAGINAS_HOSPITALES_CSV="${PAGINAS_HOSPITALES_CSV:-$DIR/datos_contactos.csv}"

JAR="$DIR/dist/PaginasAmarillasHospitalesMadrid.jar"
if [ -f "$JAR" ]; then
  exec java -jar "$JAR" "$@"
fi

SRC="$DIR/java/PaginasAmarillasHospitalesMadrid.java"
CLASSDIR="$DIR/java"
if [ ! -f "$CLASSDIR/PaginasAmarillasHospitalesMadrid.class" ] || [ "$SRC" -nt "$CLASSDIR/PaginasAmarillasHospitalesMadrid.class" ]; then
  echo "Compilando versión Java…" >&2
  javac -encoding UTF-8 -d "$CLASSDIR" "$SRC"
fi
exec java -cp "$CLASSDIR" PaginasAmarillasHospitalesMadrid "$@"
