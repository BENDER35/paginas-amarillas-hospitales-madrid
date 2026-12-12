# Páginas Amarillas de los Hospitales de Madrid

Buscador de consola para localizar **datos de contacto y personas de referencia** de los
hospitales de Madrid (Comunidad de Madrid): los hospitales públicos de la red SERMAS
(La Paz, Ramón y Cajal, Gregorio Marañón, Clínico San Carlos, 12 de Octubre, Puerta de
Hierro de Majadahonda, La Princesa, Niño Jesús, Santa Cristina, Infanta Sofía, Príncipe
de Asturias, Henares, Torrejón, Tajo, Sureste, Infanta Elena, Infanta Cristina, Infanta
Leonor, Rey Juan Carlos, Fundación Alcorcón, Severo Ochoa, Fuenlabrada, Getafe, José
Germain, Rodríguez Lafora, Virgen de la Poveda, Virgen de la Torre, Guadarrama, La
Fuenfría e Isabel Zendal), el privado concertado Fundación Jiménez Díaz, los principales
privados con urgencias (Quirónsalud Madrid, HM Sanchinarro, HM Puerta del Sur, Sanitas La
Moraleja, Vithas La Milagrosa, Ruber Internacional y Juan Bravo, Clínica Universidad de
Navarra, HLA Moncloa y Montepríncipe, San Rafael, Beata María Ana, Nuestra Señora del
Rosario) y los teléfonos generales 112 y 012 de cita/información. En total, **46 fichas**.
> ⚠️ **Verifica siempre los datos en la fuente oficial** ([Comunidad de Madrid — Salud](https://www.comunidad.madrid/servicios/salud) /
> ficha de cada centro en comunidad.madrid/centros) antes de un uso oficial.
> Los registros incluyen la columna `fuente` (consultada el 2026-12-11).
> No contiene datos personales privados: solo direcciones de gerencia/atención al paciente,
> teléfonos de centralita/servicio y webs institucionales. Si falta algún hospital
> (centros pequeños o nuevas aperturas), añádelo editando `datos_contactos.csv` (ver la guía §6).

🌐 Idiomas: [Español](README.md) · [English](README_english.md) · [Euskera](README_euskera.md) · [Bable/asturianu](README_bable.md)
📖 Guía didáctica: [Español](Guia_espanol.md) · [English](Guia_english.md) · [Euskera](Guia_euskera.md) · [Bable](Guia_bable.md)

## Dos versiones, mismos datos

| Plataforma | Tecnología | Carpeta | Ejecutable en la release |
|---|---|---|---|
| **Linux** | Java 17+ (probado con OpenJDK 25) | `java/` | `PaginasAmarillasHospitalesMadrid.jar` |
| **Windows** | C# / .NET 10 | `dotnet/PaginasAmarillasHospitalesMadrid/` | `PaginasAmarillasHospitalesMadrid.exe` (win-x64) |

Ambas leen el **mismo** fichero `datos_contactos.csv` (punto y coma, UTF-8), así que
corriges un dato una sola vez y vale para los dos programas.

## Uso rápido

**Linux (Java)**
```bash
./paginas-amarillas-hospitales-madrid.sh                  # menú interactivo
./paginas-amarillas-hospitales-madrid.sh --listar
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz"
```

**Windows (.NET)**
```bat
buscar-hospitales.cmd                               :: menú interactivo
buscar-hospitales.cmd --buscar "La Paz"
PaginasAmarillasHospitalesMadrid.exe --persona Gerencia
```

**Sin acentos también funciona**: `maranon`, `jimenez`, `nino`, `publico` encuentran
Gregorio Marañón, Jiménez Díaz, Niño Jesús y Hospital público igual (búsqueda normalizada).

## Opciones (idénticas en Java y .NET)

```
(sin opciones)          Menú interactivo
--listar | -l           Listar todos los contactos
--buscar <texto> | -b   Buscar en todos los campos
--categoria <texto>     Filtrar por categoría/tipo (Hospital público, Privado, Salud mental…)
--persona <texto>       Buscar por persona de referencia o cargo (Gerencia, Atención al Paciente…)
--telefono <texto>      Buscar por teléfono (ej.: 91727)
--detalle <id>          Mostrar un registro por su número
--exportar <fmt> <ruta> Exportar el resultado: txt | csv | json | vcf (tarjeta de contactos)
--csv <ruta>            Usar otro fichero de datos
--probar | --test       Prueba automática interna (PASS/FAIL)
--version | -v          Versión
--ayuda | -h            Ayuda
```

Códigos de salida: `0` ✅ encontrado · `1` 🔍 sin resultados · `2` ❌ error de uso.
Ideal para scripts: `programa --buscar "La Paz" || echo "no está"`.

## Compilar desde el código fuente

```bash
bash scripts/compilar.sh     # genera dist/PaginasAmarillasHospitalesMadrid.jar y el .exe win-x64
bash tests/probar.sh         # batería completa de pruebas (Java + .NET)
bash scripts/crear_release.sh 1.0.0   # ZIP de release en dist/
```

## Estructura

```
datos_contactos.csv                  Datos (fuente única, editable a mano)
java/PaginasAmarillasHospitalesMadrid.java     Versión Linux (un solo fichero, sin dependencias)
dotnet/PaginasAmarillasHospitalesMadrid/     Versión Windows (.NET 10, consola C#)
paginas-amarillas-hospitales-madrid.sh          Lanzador Linux
buscar-hospitales.cmd / .ps1             Lanzadores Windows
scripts/compilar.sh                  Compilación de ambas versiones
scripts/mirror_push.sh / mirror_sync.sh  Espejo GitHub ⇄ GitLab
tests/probar.sh                      Pruebas automáticas
.github/workflows/mirror-a-gitlab.yml, .gitlab-ci.yml   Espejo automático en CI
```

## Espejo GitHub ⇄ GitLab (bidireccional automático)

- 🌐 GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-madrid
- 🦊 GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid
- Cada push en un lado se refleja en el otro con `git push --mirror` (GitHub Actions
  y GitLab CI). Como un espejo de referencias **no crea commits nuevos**, no hay bucles.
- En local: `scripts/mirror_sync.sh` sincroniza en ambos sentidos (fusiona si divergen).
- Detalle, secretos necesarios y verificación: ver `Guia_espanol.md` §9 y `docs/MIRROR_VERIFICACION.md`.

## Añadir o corregir un contacto

Edita `datos_contactos.csv` con un editor de texto (columnas separadas por `;`):
`id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente`
Guarda en UTF-8 y listo: las dos versiones lo verán al instante. Ver la guía §6.

## Licencia

MIT — ver `LICENSE`. Proyecto ciudadano de ayuda; no es un producto oficial de la
Comunidad de Madrid ni del SERMAS. Marcas y nombres institucionales pertenecen a sus titulares.

<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`paginas-amarillas-hospitales-madrid.sh`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/paginas-amarillas-hospitales-madrid.cmd` / `windows/paginas-amarillas-hospitales-madrid.ps1`, o el proyecto .NET: `dotnet/PaginasAmarillasHospitalesMadrid/PaginasAmarillasHospitalesMadrid.csproj` | `powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-hospitales-madrid.ps1 --list` · `windows\paginas-amarillas-hospitales-madrid.cmd` |
| Android (APK) | `android/paginas-amarillas-hospitales-madrid.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/paginas-amarillas-hospitales-madrid.sh` | `bash termux/paginas-amarillas-hospitales-madrid.sh --install` · `bash termux/paginas-amarillas-hospitales-madrid.sh --list` · `bash termux/paginas-amarillas-hospitales-madrid.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-madrid · GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->
