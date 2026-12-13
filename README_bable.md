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

---

## Avisu llegal

- **Carácter non oficial:** Esti proyeutu ye una iniciativa ciudadana ya informativa, ensin vinculación cola alministración, organismu o empresa de la que se recueyen los datos. Nun ye un canal oficial d'atención nin de tramitación.
- **Veracidá y actualización:** Los datos vienen de fontes públiques y oficiales cuando asina s'indica, pero pueden contener fallos o quedar desactualizaos ensin preavisu. Verifica siempre la información na fonte oficial enantes de cualquier usu oficial o relevante.
- **Datos personales:** Solo s'inclúin datos de contautu públicos (cargos, teléfonos de centralina/servicios y webs institucionales). Si yes una persona afeutada y quies solicitar la correición, actualización o eliminación de los tos datos, abre un *issue* nesti repositoriu o contauta cola persona titular del proyeutu. El tratamientu realízase conforme al Reglamentu (UE) 2016/679 (RGPD) y la Llei Orgánica 3/2018 (LOPDGDD).
- **Propiedá intelectual y reutilización:** El códigu distribúise baxo la llicencia indicada en `LICENSE`, si esiste. Los datos y conteníos de terceros pertenecen a los sos correspondientes titulares y tienen que reutilizase respetando les condiciones publicaes por cada fonte (por exemplu, términos d'*open data* o llicencia ODbL cuando proceda).
- **Responsabilidá:** La persona autora nun responde del usu que se faiga de la información nin de los daños derivaos de decisiones tomaes basándose nella, nin de los conteníos de los sitios enllazaos. L'usu d'esti proyeutu implica aceptar esti avisu.
- **Emerxencies y unviu de currículums:** Nun uses los teléfonos, correos electrónicos nin direiciones d'esti direutoriu pa casos d'emerxencia nin pa unviar el tos currículum al departamentu de recursos humanos de nengún organismu nin empresa. Nuna emerxencia llama al 112 o contauta direutamente col serviciu oficial correspondiente, y pa unviar el tos currículum usa namái los canales oficiales d'emplegu de cada organismu o empresa. Esti proyeutu ye namái un direutoriu informativu y nun ye un canal oficial d'atención, tramitación nin selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
