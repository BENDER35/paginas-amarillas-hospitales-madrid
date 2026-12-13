# Madrilgo Ospitaleen Orri Horiak

Kontsolako bilatzailea Madrilgo ospitaleen **harremanetarako datuak eta erreferentziazko
pertsonak** aurkitzeko: SERMAS sareko ospitale publikoak (La Paz, Ramón y Cajal,
Gregorio Marañón, Clínico San Carlos, 12 de Octubre, Majadahondako Puerta de Hierro,
La Princesa, Niño Jesús haur ospitalea, Santa Cristina, Infanta Sofía, Príncipe de
Asturias, Henares, Torrejón, Tajo, Sureste, Infanta Elena, Infanta Cristina, Infanta
Leonor, Rey Juan Carlos, Fundación Alcorcón, Severo Ochoa, Fuenlabrada, Getafe, José
Germain, Rodríguez Lafora, Virgen de la Poveda, Virgen de la Torre, Guadarrama, La
Fuenfría eta Isabel Zendal), SERMASekin itundutako pribatu den Fundación Jiménez Díaz,
larrialdiak dituzten pribatu nagusiak (Quirónsalud Madrid, HM Sanchinarro, HM Puerta
del Sur, Sanitas La Moraleja, Vithas La Milagrosa, Ruber Internacional eta Juan Bravo,
Clínica Universidad de Navarra, HLA Moncloa eta Montepríncipe, San Rafael, Beata María
Ana, Nuestra Señora del Rosario) eta 112 / 012 telefono orokorrak. Guztira **46 fitxa**.
> ⚠️ **Egiaztatu datuak beti iturri ofizialean** ([Madrilgo Erkidegoa — Osasuna](https://www.comunidad.madrid/servicios/salud) /
> zentro bakoitzaren fitxa comunidad.madrid/centros helbidean) erabilera ofizialaren aurretik.
> Erregistroek `fuente` (iturria) zutabea dute (2026-12-11n kontsultatua).
> Ez du datu pertsonal pribaturik: soilik zuzendaritza/pazienteentzako arreta helbideak,
> zentralita/zerbitzu telefonoak eta webgune instituzionalak. Ospitaleren bat falta bada
> (zentro txikiak edo irekiera berriak), gehitu `datos_contactos.csv` fitxategia
> editatuz (ikus gida 6. §).

🌐 Hizkuntzak: [Español](README.md) · [English](README_english.md) · [Euskera](README_euskera.md) · [Bable/asturianu](README_bable.md)
📖 Gida didaktikoa: [Español](Guia_espanol.md) · [English](Guia_english.md) · [Euskera](Guia_euskera.md) · [Bable](Guia_bable.md)

## Bi bertsio, datu berak

| Plataforma | Teknologia | Karpeta | Releaseko exekutagarria |
|---|---|---|---|
| **Linux** | Java 17+ (OpenJDK 25ekin probatua) | `java/` | `PaginasAmarillasHospitalesMadrid.jar` |
| **Windows** | C# / .NET 10 | `dotnet/PaginasAmarillasHospitalesMadrid/` | `PaginasAmarillasHospitalesMadrid.exe` (win-x64) |

Biek **fitxategi bera** irakurtzen dute: `datos_contactos.csv` (puntu eta koma, UTF-8),
beraz datu bat behin zuzentzeak bi programentzat balio du.

## Erabilera azkarra

**Linux (Java)**
```bash
./paginas-amarillas-hospitales-madrid.sh                  # menu interaktiboa
./paginas-amarillas-hospitales-madrid.sh --listar
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz"
```

**Windows (.NET)**
```bat
buscar-hospitales.cmd                               :: menu interaktiboa
buscar-hospitales.cmd --buscar maranon
PaginasAmarillasHospitalesMadrid.exe --persona Gerencia
```

**Azendurarik gabe ere funtzionatzen du**: `maranon`, `jimenez`, `nino`, `publico`
bilatzeak Gregorio Marañón, Jiménez Díaz, Niño Jesús eta Hospital público aurkitzen
ditu berdin (bilaketa normalizatua).

## Aukerak (berdinak Java eta .NETen)

```
(aukerarik gabe)        Menu interaktiboa
--listar | -l           Kontaktua guztiak zerrendatu
--buscar <testua> | -b  Eremu guztietan bilatu
--categoria <testua>    Kategoria/motaren arabera iragazi (Hospital público, Privado…)
--persona <testua>      Erreferentziazko pertsona edo karguaren arabera bilatu
--telefono <testua>     Telefonoaren arabera bilatu (adib.: 91727)
--detalle <id>          Erregistro bat bere zenbakiaren arabera erakutsi
--exportar <fmt> <bidea> Emaitza esportatu: txt | csv | json | vcf (kontaktu-txartela)
--csv <bidea>           Beste datu-fitxategi bat erabili
--probar | --test       Barneko proba automatikoa (PASS/FAIL)
--version | -v          Bertsioa
--ayuda | -h            Laguntza
```

Irteera kodeak: `0` ✅ aurkitua · `1` 🔍 emaitzarik ez · `2` ❌ erabilera errorea.

## Iturburutik konpilatzea

```bash
bash scripts/compilar.sh     # dist/PaginasAmarillasHospitalesMadrid.jar eta win-x64 .exe sortzen ditu
bash tests/probar.sh         # proba-sorta osoa (Java + .NET)
bash scripts/crear_release.sh 1.0.0   # releaseko ZIPa dist/ karpetan
```

## Egitura

```
datos_contactos.csv                        Datuak (iturri bakarra, eskuz editagarria)
java/PaginasAmarillasHospitalesMadrid.java   Linux bertsioa (fitxategi bakarra, mendekotasunik gabe)
dotnet/PaginasAmarillasHospitalesMadrid/     Windows bertsioa (.NET 10, C# kontsola)
paginas-amarillas-hospitales-madrid.sh          Linux abiarazlea
buscar-hospitales.cmd / .ps1                  Windows abiarazleak
scripts/compilar.sh                        Bi bertsioen konpilazioa
scripts/mirror_push.sh / mirror_sync.sh    GitHub ⇄ GitLab ispilu
tests/probar.sh                            Proba automatikoak
.github/workflows/mirror-a-gitlab.yml, .gitlab-ci.yml   CI ispilu automatikoa
```

## GitHub ⇄ GitLab ispilu (automatiko bi norabideetan)

- 🌐 GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-madrid
- 🦊 GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid
- Alde bateko push bakoitza beste aldera islatzen da `git push --mirror` komandoarekin
  (GitHub Actions eta GitLab CI). Erreferentziak ispilatzeak **ez du commit berririk
  sortzen**, beraz ez dago begiztarik.
- Tokian: `scripts/mirror_sync.sh` scriptak bi norabideetan sinkronizatzen du
  (dibergitzen badira, fusionatzen du).
- Xehetasunak, beharrezko sekretuak eta egiaztapena: ikusi `Guia_euskera.md` 9. § eta
  `docs/MIRROR_VERIFICACION.md`.

## Kontaktua gehitu edo zuzendu

Editatu `datos_contactos.csv` testu-editore batekin (`;` karakterez bereizitako zutabeak):
`id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente`
Gorde UTF-8n eta listo: bi bertsioek berehala ikusiko dute. Ikusi gida 6. §.

## Lizentzia

MIT — ikusi `LICENSE`. Herritarrei laguntzeko proiektua; ez da Madrilgo Erkidegoaren
edo SERMASen produktu ofiziala. Markak eta izen instituzionalak dagozkien titularrenak dira.

---

## Lege-oharra

- **Izaki ez-ofiziala:** Proiektu hau herritarren ekimen informatiboa da, eta ez du loturarik datuak biltzen diren administrazio, erakunde edo enpresarekin. Ez da arreta edo tramiteetarako bide ofizial bat.
- **Egiazintasuna eta eguneratzea:** Datuak iturri publiko eta ofizialetatik datoz, hala adierazita dagoenean, baina akatsak izan ditzakete edo eguneratu gabe gelditu daitezke aurretiko abisurik gabe. Egiaztatu informazioa beti iturri ofizialean, erabilera ofizial edo garrantzitsuren aurretik.
- **Datu pertsonalak:** Harremanetarako datu publikoak bakarrik sartzen dira (kargu publikoak, zentralitako eta zerbitzuetako telefonoak, eta erakunde-webguneak). Kaltetutako pertsona bazara eta zure datuen zuzenketa, eguneratzea edo ezabatzea eskatu nahi baduzu, ireki *issue* bat biltegi honetan edo jarri harremanetan proiektuaren titularrarekin. Tratamendua (EB) 2016/679 Erregelamenduaren (DBEO/GDPR) eta 3/2018 Lege Organikoaren (LOPDGDD) arabera egiten da.
- **Jabetza intelektuala eta berrerabilpena:** Kodea `LICENSE` fitxategian adierazitako lizentziaren babesean banatzen da, halakorik badago. Hirugarrenen datuak eta edukiak dagozkien titularrenak dira, eta iturri bakoitzak argitaratutako baldintzak errespetatuz berrerabili behar dira (adibidez, open data baldintzak edo ODbL lizentzia, hala dagokionean).
- **Erantzukizuna:** Egilea ez da informazioaren erabileraz, horretan oinarritutako erabakietatik sortutako kalteez, ezta estekatutako guneetako edukiez ere erantzule egiten. Proiektu hau erabiltzeak lege-oharra onartzea dakar.
- **Larrialdiak eta curriculumak bidaltzea:** Ez erabili direktorio honetako telefonoak, helbide elektronikoak ezta helbideak ere larrialdietarako edo erakunderen edo enpresaren giza baliabideen sailera zure curriculuma bidaltzeko. Larrialdi-kasu batean deitu 112 zenbakira edo jarri harremanetan zuzenean dagokion zerbitzu ofizialarekin, eta zure curriculuma bidaltzeko erabili erakunde edo enpresa bakoitzaren lan-kanal ofizialak bakarrik. Proiektu hau informazio-direktorio bat baino ez da, eta ez da arreta, izapide edo langileen hautaketarako bide ofizial bat.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
