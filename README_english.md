# Yellow Pages of the Hospitals of Madrid

Console search tool to find **contact details and reference persons** for Madrid hospitals
(Community of Madrid): the public SERMAS-network hospitals (La Paz, Ramón y Cajal,
Gregorio Marañón, Clínico San Carlos, 12 de Octubre, Puerta de Hierro in Majadahonda,
La Princesa, Niño Jesús children's hospital, Santa Cristina, Infanta Sofía, Príncipe de
Asturias, Henares, Torrejón, Tajo, Sureste, Infanta Elena, Infanta Cristina, Infanta
Leonor, Rey Juan Carlos, Fundación Alcorcón, Severo Ochoa, Fuenlabrada, Getafe, José
Germain, Rodríguez Lafora, Virgen de la Poveda, Virgen de la Torre, Guadarrama, La
Fuenfría and Isabel Zendal), the publicly-funded private Fundación Jiménez Díaz, the main
private hospitals with emergency departments (Quirónsalud Madrid, HM Sanchinarro, HM
Puerta del Sur, Sanitas La Moraleja, Vithas La Milagrosa, Ruber Internacional and Juan
Bravo, Clínica Universidad de Navarra, HLA Moncloa and Montepríncipe, San Rafael, Beata
María Ana, Nuestra Señora del Rosario) and the general 112 / 012 numbers. **46 records** in total.
> ⚠️ **Always verify the data on the official source** ([Community of Madrid — Health](https://www.comunidad.madrid/servicios/salud) /
> each centre's page at comunidad.madrid/centros) before any official use.
> Records include a `fuente` (source) column (checked 2026-12-11).
> No private personal data: only management / patient-care addresses, switchboard/service
> phone numbers and institutional websites. If a hospital is missing (small centres or new
> openings), add it by editing `datos_contactos.csv` (see guide §6).

🌐 Languages: [Español](README.md) · [English](README_english.md) · [Euskera](README_euskera.md) · [Bable/asturianu](README_bable.md)
📖 Teaching guide: [Español](Guia_espanol.md) · [English](Guia_english.md) · [Euskera](Guia_euskera.md) · [Bable](Guia_bable.md)

## Two versions, same data

| Platform | Technology | Folder | Release executable |
|---|---|---|---|
| **Linux** | Java 17+ (tested with OpenJDK 25) | `java/` | `PaginasAmarillasHospitalesMadrid.jar` |
| **Windows** | C# / .NET 10 | `dotnet/PaginasAmarillasHospitalesMadrid/` | `PaginasAmarillasHospitalesMadrid.exe` (win-x64) |

Both read the **same** `datos_contactos.csv` file (semicolon-separated, UTF-8), so you
fix a value once and both programs see it.

## Quick use

**Linux (Java)**
```bash
./paginas-amarillas-hospitales-madrid.sh                  # interactive menu
./paginas-amarillas-hospitales-madrid.sh --listar
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz"   # --buscar = --search
```

**Windows (.NET)**
```bat
buscar-hospitales.cmd                               :: interactive menu
buscar-hospitales.cmd --buscar maranon
PaginasAmarillasHospitalesMadrid.exe --persona Gerencia
```

**Accent-free search works too**: `maranon`, `jimenez`, `nino`, `publico` find Gregorio
Marañón, Jiménez Díaz, Niño Jesús and Hospital público just the same (normalised search).

## Options (identical in Java and .NET)

```
(no options)            Interactive menu
--listar | -l           List all contacts
--buscar <text> | -b    Search all fields
--categoria <text>      Filter by category/type (Hospital público, Privado, Salud mental…)
--persona <text>        Search by reference person or role (Gerencia, Atención al Paciente…)
--telefono <text>       Search by phone (e.g. 91727)
--detalle <id>          Show one record by its number
--exportar <fmt> <path> Export the result: txt | csv | json | vcf (contact card)
--csv <path>            Use another data file
--probar | --test       Built-in self-test (PASS/FAIL)
--version | -v          Version
--ayuda | -h            Help
```

Exit codes: `0` ✅ found · `1` 🔍 no results · `2` ❌ usage error.
Handy in scripts: `program --buscar "La Paz" || echo "not there"`.

## Build from source

```bash
bash scripts/compilar.sh       # builds dist/PaginasAmarillasHospitalesMadrid.jar and the win-x64 .exe
bash tests/probar.sh           # full test suite (Java + .NET)
bash scripts/crear_release.sh 1.0.0    # release ZIP in dist/
```

## Structure

```
datos_contactos.csv                        Data (single source, hand-editable)
java/PaginasAmarillasHospitalesMadrid.java   Linux version (one file, no dependencies)
dotnet/PaginasAmarillasHospitalesMadrid/   Windows version (.NET 10, C# console)
paginas-amarillas-hospitales-madrid.sh        Linux launcher
buscar-hospitales.cmd / .ps1                  Windows launchers
scripts/compilar.sh                        Builds both versions
scripts/mirror_push.sh / mirror_sync.sh    GitHub ⇄ GitLab mirror
tests/probar.sh                            Automatic tests
.github/workflows/mirror-a-gitlab.yml, .gitlab-ci.yml   Automatic CI mirror
```

## GitHub ⇄ GitLab mirror (automatic bidirectional)

- 🌐 GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-madrid
- 🦊 GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid
- Every push on one side is mirrored to the other with `git push --mirror` (GitHub
  Actions and GitLab CI). Mirroring refs **creates no new commits**, so no loops.
- Locally: `scripts/mirror_sync.sh` syncs both ways (merges if diverged).
- Details, required secrets and verification: see `Guia_english.md` §9 and `docs/MIRROR_VERIFICACION.md`.

## Add or correct a contact

Edit `datos_contactos.csv` in a text editor (columns separated by `;`):
`id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente`
Save as UTF-8 and both versions see it instantly. See guide §6.

## Licence

MIT — see `LICENSE`. Citizen help project; not an official Community of Madrid or SERMAS
product. Trademarks and institutional names belong to their owners.
