#!/bin/bash
# Prueba automática: Java (Linux) y .NET (donde haya SDK). Sale con código !=0 si algo falla.
set -u
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$DIR"
export PAGINAS_HOSPITALES_CSV="$DIR/datos_contactos.csv"
FALLOS=0
LOG=/tmp/paginas-hospitales-prueba.log

ok()   { echo "PASS $1"; }
fail() { echo "FAIL $1"; sed 's/^/    /' "$LOG" 2>/dev/null | head -n 20; FALLOS=$((FALLOS+1)); }

ejecuta() { local n="$1"; shift; if "$@" >"$LOG" 2>&1; then ok "$n"; else fail "$n"; fi; }
ejecuta_grep() { local n="$1" p="$2"; shift 2; if "$@" >"$LOG" 2>&1 && grep -qi "$p" "$LOG"; then ok "$n"; else fail "$n"; fi; }

echo "== Compilar Java =="
javac -encoding UTF-8 -d java java/PaginasAmarillasHospitalesMadrid.java >"$LOG" 2>&1 || fail "compilar Java"

ejecuta       "java --version" java -cp java PaginasAmarillasHospitalesMadrid --version
ejecuta       "java --probar (interna)" java -cp java PaginasAmarillasHospitalesMadrid --probar
ejecuta       "java --listar" java -cp java PaginasAmarillasHospitalesMadrid --listar
ejecuta_grep  "java --buscar 'La Paz'" "La Paz" java -cp java PaginasAmarillasHospitalesMadrid --buscar "La Paz"
ejecuta_grep  "java --buscar maranon (sin ñ)" "Marañón" java -cp java PaginasAmarillasHospitalesMadrid --buscar maranon
ejecuta       "java --buscar JIMENEZ (mayúsculas, sin acento)" java -cp java PaginasAmarillasHospitalesMadrid --buscar JIMENEZ
ejecuta_grep  "java --persona Gerencia" "Gerencia" java -cp java PaginasAmarillasHospitalesMadrid --persona Gerencia
ejecuta       "java --persona 'Atención al Paciente'" java -cp java PaginasAmarillasHospitalesMadrid --persona "Atención al Paciente"
ejecuta       "java --categoria Privado" java -cp java PaginasAmarillasHospitalesMadrid --categoria Privado
ejecuta       "java --categoria 'Hospital público'" java -cp java PaginasAmarillasHospitalesMadrid --categoria "Hospital público"
ejecuta       "java --telefono 91727" java -cp java PaginasAmarillasHospitalesMadrid --telefono 91727
ejecuta_grep  "java --detalle 3" "La Paz" java -cp java PaginasAmarillasHospitalesMadrid --detalle 3
ejecuta       "java exportar json" java -cp java PaginasAmarillasHospitalesMadrid --buscar "La Paz" --exportar json /tmp/paginas-hospitales.json
if [ -s /tmp/paginas-hospitales.json ] && grep -q nombre /tmp/paginas-hospitales.json; then ok "json contiene datos"; else echo "FAIL json contiene datos"; FALLOS=$((FALLOS+1)); fi
ejecuta       "java exportar vcf" java -cp java PaginasAmarillasHospitalesMadrid --exportar vcf /tmp/paginas-hospitales.vcf
if grep -q VCARD /tmp/paginas-hospitales.vcf 2>/dev/null; then ok "vcf contiene VCARD"; else echo "FAIL vcf contiene VCARD"; FALLOS=$((FALLOS+1)); fi

java -cp java PaginasAmarillasHospitalesMadrid --buscar zzzznoexiste >"$LOG" 2>&1; [ $? -eq 1 ] && ok "java sin resultados -> sale 1" || fail "java sin resultados -> sale 1"
java -cp java PaginasAmarillasHospitalesMadrid --inventado >"$LOG" 2>&1;        [ $? -eq 2 ] && ok "java opción desconocida -> sale 2" || fail "java opción desconocida -> sale 2"
printf '1\n0\n' | java -cp java PaginasAmarillasHospitalesMadrid >"$LOG" 2>&1;  [ $? -eq 0 ] && ok "java interactivo (tubería 1+0)" || fail "java interactivo (tubería 1+0)"
ejecuta       "lanzador paginas-amarillas-hospitales-madrid.sh" ./paginas-amarillas-hospitales-madrid.sh --buscar "Gregorio Marañón"

if command -v dotnet >/dev/null 2>&1; then
  echo "== .NET =="
  ejecuta "dotnet build" dotnet build dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj --nologo -v q
  ejecuta       "dotnet --probar (interna)" dotnet run --project dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj --no-build -- --probar
  ejecuta_grep  "dotnet --buscar 'La Paz'" "La Paz" dotnet run --project dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj --no-build -- --buscar "La Paz"
  ejecuta_grep  "dotnet --buscar maranon (sin ñ)" "Marañón" dotnet run --project dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj --no-build -- --buscar maranon
  ejecuta       "dotnet --persona Gerencia" dotnet run --project dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj --no-build -- --persona Gerencia
  ejecuta       "dotnet --listar" dotnet run --project dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj --no-build -- --listar
  ejecuta       "dotnet exportar json" dotnet run --project dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj --no-build -- --exportar json /tmp/paginas-hospitales-dotnet.json
else
  echo "AVISO: dotnet no está instalado; se omite .NET."
fi

echo
if [ "$FALLOS" -eq 0 ]; then echo "RESULTADO: TODO CORRECTO ✔"; else echo "RESULTADO: $FALLOS FALLO(S) ✘"; exit 1; fi
