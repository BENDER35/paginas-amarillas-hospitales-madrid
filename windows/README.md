# Windows — Páginas Amarillas de los Hospitales de Madrid

Versión Windows de este repo.

- Proyecto .NET (Windows): `dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj`
- Lanzador/es en raíz: `buscar-hospitales.cmd`, `buscar-hospitales.ps1`

Uso:

```powershell
 powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-hospitales-madrid.ps1 --list
 windows\paginas-amarillas-hospitales-madrid.cmd
```

El lanzador detecta .exe publicado, proyecto .NET, lanzador PowerShell/CMD de la raíz, Python, Java o shell vía WSL (ver PLATAFORMAS.md).
