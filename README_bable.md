# Páxines Amarilles de los Hospitales de Madrid

Buscador de consola pa llocalizar **datos de contautu y persones de referencia** de los
hospitales de Madrid (Comunidá de Madrid): los hospitales públicos de la rede SERMAS
(La Paz, Ramón y Cajal, Gregorio Marañón, Clínico San Carlos, 12 de Octubre, Puerta de
Hierro de Majadahonda, La Princesa, Niño Jesús infantil, Santa Cristina, Infanta Sofía,
Príncipe de Asturias, Henares, Torrejón, Tajo, Sureste, Infanta Elena, Infanta Cristina,
Infanta Leonor, Rey Juan Carlos, Fundación Alcorcón, Severo Ochoa, Fuenlabrada, Getafe,
José Germain, Rodríguez Lafora, Virgen de la Poveda, Virgen de la Torre, Guadarrama, La
Fuenfría y Isabel Zendal), el priváu alcordáu Fundación Jiménez Díaz, los principales
priváos con urxencies (Quirónsalud Madrid, HM Sanchinarro, HM Puerta del Sur, Sanitas La
Moraleja, Vithas La Milagrosa, Ruber Internacional y Juan Bravo, Clínica Universidad de
Navarra, HLA Moncloa y Montepríncipe, San Rafael, Beata María Ana, Nuestra Señora del
Rosario) y los teléfonos xenerales 112 y 012 de cita/información. En total, **46 fiches**.
> ⚠️ **Verifica siempres los datos na fonte oficial** ([Comunidá de Madrid — Salú](https://www.comunidad.madrid/servicios/salud) /
> ficha de cada centru en comunidad.madrid/centros) enantes d'un usu oficial.
> Los rexistros inclúin la columna `fuente` (consultada'l 2026-12-11).
> Nun contién datos personales privaos: solo direiciones de xerencia/atención al paciente,
> teléfonos de centralina/serviciu y web institucionales. Si falta dalgún hospital
> (centros pequeños o nueves apertures), añádelu editando `datos_contactos.csv` (ver guía §6).

🌐 Idiomes: [Español](README.md) · [English](README_english.md) · [Euskera](README_euskera.md) · [Bable/asturianu](README_bable.md)
📖 Guía didáctica: [Español](Guia_espanol.md) · [English](Guia_english.md) · [Euskera](Guia_euskera.md) · [Bable](Guia_bable.md)

## Dos versiones, mesmos datos

| Plataforma | Teunoloxía | Carpeta | Executable na release |
|---|---|---|---|
| **Linux** | Java 17+ (probáu con OpenJDK 25) | `java/` | `PaginasAmarillasHospitalesMadrid.jar` |
| **Windows** | C# / .NET 10 | `dotnet/PaginasAmarillasHospitalesMadrid/` | `PaginasAmarillasHospitalesMadrid.exe` (win-x64) |

Dambes versiones lleen el **mesmu** ficheru `datos_contactos.csv` (puntu y coma, UTF-8),
asina que corrixes un dau una sola vegada y val pa dambos programes.

## Usu rápidu

**Linux (Java)**
```bash
./paginas-amarillas-hospitales-madrid.sh                  # menú interactivu
./paginas-amarillas-hospitales-madrid.sh --listar
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz"
```

**Windows (.NET)**
```bat
buscar-hospitales.cmd                               :: menú interactivu
buscar-hospitales.cmd --buscar maranon
PaginasAmarillasHospitalesMadrid.exe --persona Gerencia
```

**Sin acentos tamién funciona**: `maranon`, `jimenez`, `nino`, `publico` encuentran
Gregorio Marañón, Jiménez Díaz, Niño Jesús y Hospital público igual (busca normalizada).

## Opciones (idéntiques en Java y .NET)

```
(sin opciones)          Menú interactivu
--listar | -l           Listar tolos contautos
--buscar <testu> | -b   Buscar en tolos campos
--categoria <testu>     Filtrar por categoría/tipo (Hospital público, Privado…)
--persona <testu>       Buscar por persona de referencia o cargu
--telefono <testu>      Buscar por telefónu (ex.: 91727)
--detalle <id>          Amuesar un rexistru pol so númberu
--exportar <fmt> <ruta> Exportar el resultáu: txt | csv | json | vcf (tarxeta de contautos)
--csv <ruta>            Usar otru ficheru de datos
--probar | --test       Prueba automática interna (PASS/FAIL)
--version | -v          Versión
--ayuda | -h            Ayuda
```

Códigos de salida: `0` ✅ atopáu · `1` 🔍 ensin resultaos · `2` ❌ error d'usu.

## Compilar dende'l códigu fonte

```bash
bash scripts/compilar.sh     # xenera dist/PaginasAmarillasHospitalesMadrid.jar y el .exe win-x64
bash tests/probar.sh         # batería completa de pruebes (Java + .NET)
bash scripts/crear_release.sh 1.0.0   # ZIP de release en dist/
```

## Estructura

```
datos_contactos.csv                        Datos (fonte única, editable a mano)
java/PaginasAmarillasHospitalesMadrid.java   Versión Linux (un solu ficheru, ensin dependencies)
dotnet/PaginasAmarillasHospitalesMadrid/     Versión Windows (.NET 10, consola C#)
paginas-amarillas-hospitales-madrid.sh          Lanzador Linux
buscar-hospitales.cmd / .ps1                  Lanzadores Windows
scripts/compilar.sh                        Compilación de dambes versiones
scripts/mirror_push.sh / mirror_sync.sh    Espeyu GitHub ⇄ GitLab
tests/probar.sh                            Pruebes automátiques
.github/workflows/mirror-a-gitlab.yml, .gitlab-ci.yml   Espeyu automáticu en CI
```

## Espeyu GitHub ⇄ GitLab (bidireccional automáticu)

- 🌐 GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-madrid
- 🦊 GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid
- Cada push nun llau refléxase nel otru con `git push --mirror` (GitHub Actions
  y GitLab CI). Como un espeyu de referencies **nun crea commits nuevos**, nun hai bucles.
- En local: `scripts/mirror_sync.sh` sincroniza en dambos sentíos (fusiona si diverxen).
- Detalle, secretos necesarios y verificación: ver `Guia_bable.md` §9 y `docs/MIRROR_VERIFICACION.md`.

## Añadir o correxir un contautu

Edita `datos_contactos.csv` con un editor de testu (columnes dixebraes por `;`):
`id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente`
Guarda en UTF-8 y llistu: dambes versiones veránlo al instante. Ver guía §6.

## Llicencia

MIT — ver `LICENSE`. Proyeutu ciudadanu d'ayuda; nun ye un productu oficial de la
Comunidá de Madrid nin del SERMAS. Marques y nomes institucionales pertenecen a los sos titulares.
