@echo off
rem Páginas Amarillas de los Hospitales de Madrid de Alarcon - lanzador Windows (.NET)
setlocal
set "DIR=%~dp0"
set "PAGINAS_HOSPITALES_CSV=%DIR%datos_contactos.csv"
if exist "%DIR%PaginasAmarillasHospitalesMadrid.exe" (
  "%DIR%PaginasAmarillasHospitalesMadrid.exe" %*
  exit /b %ERRORLEVEL%
)
if exist "%DIR%dist\PaginasAmarillasHospitalesMadrid.exe" (
  "%DIR%dist\PaginasAmarillasHospitalesMadrid.exe" %*
  exit /b %ERRORLEVEL%
)
if exist "%DIR%dotnet\PaginasAmarillasHospitalesMadrid\PaginasAmarillasHospitalesMadrid.csproj" (
  dotnet run --project "%DIR%dotnet\PaginasAmarillasHospitalesMadrid\PaginasAmarillasHospitalesMadrid.csproj" -- %*
  exit /b %ERRORLEVEL%
)
echo No se encontro el ejecutable ni el proyecto .NET. Revisa la Guia_espanol.md
exit /b 2
