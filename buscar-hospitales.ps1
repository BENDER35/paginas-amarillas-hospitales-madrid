# Páginas Amarillas de los Hospitales de Madrid — lanzador Windows (.NET / PowerShell)
# Uso: .\buscar-hospitales.ps1 --buscar movilidad
$Dir = Split-Path -Parent $MyInvocation.MyCommand.Path
$env:PAGINAS_HOSPITALES_CSV = Join-Path $Dir "datos_contactos.csv"
$Exe = Join-Path $Dir "PaginasAmarillasHospitalesMadrid.exe"
if (-not (Test-Path $Exe)) { $Exe = Join-Path $Dir "dist\PaginasAmarillasHospitalesMadrid.exe" }
$Proj = Join-Path $Dir "dotnet\PaginasAmarillasHospitalesMadrid\PaginasAmarillasHospitalesMadrid.csproj"
if (Test-Path $Exe) { & $Exe @args; exit $LASTEXITCODE }
if (Test-Path $Proj) { dotnet run --project $Proj -- @args; exit $LASTEXITCODE }
Write-Error "No se encontro el ejecutable ni el proyecto .NET. Revisa Guia_espanol.md"
exit 2
