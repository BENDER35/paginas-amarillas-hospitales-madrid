# Gida didaktikoa — Madrilgo Ospitaleen Orri Horiak

Hasierakoentzat urrats-urratsekoa den gida. Amaieran ariketak 🧪 eta arazoen
konponbidea 🔧 aurkituko dituzu. Beste bertsioak: [Español](Guia_espanol.md) ·
[English](Guia_english.md) · [Bable](Guia_bable.md).

---

## 1. Zer da programa hau?

Madrilgo ospitaleen **telefono-agenda bat kontsolan** da. Hamarnaka web-orri ireki
beharrean, hitz bat idazten duzu (`La Paz`, `privado`, `Getafe`, telefono bat…) eta
berehala erakusten dizu: ospitalea, erreferentziazko pertsona eta kargua, telefonoa,
posta elektronikoa, helbidea, weba, ordutegia, oharrak eta iturria.

- **Interneterik gabe** funtzionatzen du: datuak `datos_contactos.csv` fitxategian
  daude (46 fitxa: SERMAS sareko ospitale publikoak, itundutako Fundación Jiménez Díaz,
  pribatu nagusiak eta 112/012 telefonoak; 2026-12-11n comunidad.madriden kontsultatua).
- **Bi bertsio biki** daude: Java Linuxerako eta .NET (C#) Windowserako, komando
  berberekin. Irakurri zure sistemaren atala.
- ⚠️ Datu **publikoak eta orientagarriak** dira. Izapide ofizial baten aurretik,
  egiaztatu [comunidad.madrid/servicios/salud](https://www.comunidad.madrid/servicios/salud)
  eta zentro bakoitzaren fitxa ofizialean (`comunidad.madrid/centros/...`).
  Ez sartu inoiz datu pribaturik CSVan.
- **Erreferentziazko pertsonak:** pribatutasuna dela eta, eta zuzendaritza txandakatzen
  denez, programa honek ez ditu zuzendarien izenak asmatzen. Fitxa bakoitzak
  **Gerencia / Atención al Paciente** (ospitale zuzendaritza) adierazten du
  erreferentziatzat, zentralita ofizialarekin; izen zehatza eta eguneratua zentroaren
  webguneko antoligraman kontsultatzen da. Aurkitu `--persona Gerencia` edo
  `--persona "Atención al Paciente"` komandoekin. «Ospitale guztiak» = SERMAS sareko
  ospitale publiko guztiak + larrialdiak dituzten pribatu nagusiak; zentro txikiren bat
  edo irekiera berri bat falta bada, gehitu zeuk minutu batean (6. §).

## 2. Beharrezkoak

| | Linux (Java) | Windows (.NET) |
|---|---|---|
| Behar duzu | Java 17 edo berriagoa (`java -version`) | Windows 10/11. Releaseko `.exe` erabiltzen baduzu, **beste ezer ez**. Konpilatzeko, .NET SDK 10 |
| Konpilatzeko | `javac` (JDKan dago) | `dotnet` terminalean |

Ez dakizu Java duzun? Ireki terminala eta idatzi `java -version`. «command not found»
ateratzen bada, instalatu `default-jdk` paketea (Ubuntu/Debian: `sudo apt install default-jdk`)
edo erabili releaseko `.jar` instalatutako Java ≥17 edozeinekin.

## 3. Instalazioa

### A aukera — deskargatutako releasea (errazena)
1. Deskargatu releaseko ZIPa (`PaginasAmarillasHospitalesMadrid-v1.0.0.zip`).
2. Deskonprimitu nahi duzun lekuan (adib.: `~/Documentos/paginas-amarillas-hospitales-madrid`).
3. **Garrantzitsua:** utzi `datos_contactos.csv` exekutagarrien ondoan (horrela dator).

### B aukera — kodetik (GitHub/GitLab)
```bash
git clone https://github.com/BENDER35/paginas-amarillas-hospitales-madrid.git
cd paginas-amarillas-hospitales-madrid
bash scripts/compilar.sh        # dist/*.jar eta Windowseko .exe sortzen ditu
```

## 4. Erabilera Linuxen (Java)

```bash
./paginas-amarillas-hospitales-madrid.sh                  # menu interaktiboa
./paginas-amarillas-hospitales-madrid.sh --listar         # 46 fitxak ikusi
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz"
./paginas-amarillas-hospitales-madrid.sh --persona Gerencia
./paginas-amarillas-hospitales-madrid.sh --categoria Privado
./paginas-amarillas-hospitales-madrid.sh --telefono 91727
./paginas-amarillas-hospitales-madrid.sh --detalle 5      # Gregorio Marañón
```
Abiarazlerik gabe: `javac -encoding UTF-8 -d java java/PaginasAmarillasHospitalesMadrid.java` eta gero
`java -cp java PaginasAmarillasHospitalesMadrid --buscar maranon`.
Jararekin: `java -jar dist/PaginasAmarillasHospitalesMadrid.jar --listar`.

## 5. Erabilera Windowsen (.NET)

```bat
buscar-hospitales.cmd                              :: menu interaktiboa
buscar-hospitales.cmd --buscar "La Paz"
buscar-hospitales.ps1 --persona Gerencia           :: PowerShelltik
PaginasAmarillasHospitalesMadrid.exe --listar      :: releaseko exekutagarria
```
Kodetik: ireki terminala `dotnet\PaginasAmarillasHospitalesMadrid` karpetan eta exekutatu
`dotnet run -- --buscar maranon`.

## 6. Datuak ulertzea eta editatzea (datos_contactos.csv)

Lerro bakoitza fitxa bat da; zutabeak `;` (puntu eta koma) karakterearekin bereizten dira:
```
id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente
3;Hospital Universitario La Paz;Hospital público;Hospital público SERMAS;Gerencia / Atención al Paciente;Dirección del hospital;91 727 70 00;—;Paseo de la Castellana 261, 28046 Madrid;https://www.comunidad.madrid/centros/hospital-universitario-paz;24 h urgencias;Centralita 91 727 70 00;comunidad.madrid — Hospital Universitario La Paz (consultado 2026-12-11)
```
Ospitale bat gehitzeko: kopiatu lerro bat, aldatu `id` zenbaki berri batera (47, 48…),
bete eremuak (pertsona = kargu publikoa, adib.: `Gerencia / Atención al Paciente`),
jarri URL ofiziala `fuente` zutabean eta gorde **UTF-8n**. Ez erabili `;` eremu baten
barruan; erabili komak. Berehala bilatu ahal izango duzu.

Trikimailua: bilaketak **maiuskulak, azentuak eta ñ-a alde batera uzten ditu**:
`maranon` = `Marañón`, `jimenez` = `Jiménez Díaz`, `nino` = `Niño Jesús`.

## 7. Emaitzak esportatzea

```bash
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz" --exportar json resultados.json
./paginas-amarillas-hospitales-madrid.sh --categoria Privado --exportar vcf privados.vcf
buscar-hospitales.cmd --exportar csv todos.csv
```
Formatuak: `txt` (fitxak), `csv` (kalkulu-orria), `json` (beste aplikazioentzat) eta
`vcf` (mugikorrean/helbide-liburuan inportatzen diren txartelak). Lehenago iragazki bat
jarriz gero, iragazki hori bakarrik esportatzen da.

## 8. Funtzionatzen duela probatzea

```bash
./paginas-amarillas-hospitales-madrid.sh --probar     # barneko proba azkarra
bash tests/probar.sh                                  # Java + .NET proba-sorta osoa
```
`RESULTADO: TODO CORRECTO ✔` amaitu behar du. Windowsen, `.exe`k ere `--probar` dakar
(Windows binarioa Winen exekutatuta ere egiaztatua).

## 9. GitHub ⇄ GitLab: ispilu automatiko bi norabideetan

Proiektua bi tokitan bizi da aldi berean eta **bere kabuz sinkronizatzen dira**:
GitHub (`BENDER35/paginas-amarillas-hospitales-madrid`) eta GitLab
(`BENDER_5000/paginas-amarillas-hospitales-madrid`).

- **Automatikoa hodeian:** GitHuberako push batek `.github/workflows/mirror-a-gitlab.yml`
  abiarazten du ( `GITLAB_MIRROR_TOKEN` sekretua erabiltzen du) eta GitLaberako push
  batek `.gitlab-ci.yml` fitxategiko `mirror-a-github` lana abiarazten du
  (`GITHUB_TOKEN` aldagaia erabiltzen du). Biek `git push --mirror` egiten dute:
  adarrak eta etiketak kopiatzen dituzte **commit berririk sortu gabe**, horregatik ez
  dago betiko begiztarik (beste aldeak commit bera du dagoeneko). Gainera,
  `.github/workflows/espejo-gitlab-a-github-programado.yml` 15 minutuan behin
  exekutatzen da eta GitHubera islatzen du GitLabek gehiago duena (fast-forward
  soilik; dibergentzia badago, ez du ezer ukitzen). Horrela ispilua funtzionatzen du
  GitLab CI runneren kuota agortuta ere.
- **Zure ordenagailuan:** `bash scripts/mirror_push.sh` (bi aldeetara igo) eta
  `bash scripts/mirror_sync.sh` (bi norabideetan: alde bat aurrerago badago bestera
  bultzatzen du; biek commit berriak badituzte, fusionatu eta emaitza igotzen du).
- **Klon berri batean martxan jartzea:** gehitu bi urrunekoak eta sekretuak:
  ```bash
  git remote add origin https://github.com/BENDER35/paginas-amarillas-hospitales-madrid.git
  git remote add gitlab https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid.git
  ```
  GitHub → Ezarpenak → *Secrets and variables → Actions*: `GITLAB_MIRROR_TOKEN`
  ( `api`/`write_repository` baimenarekin GitLab tokena).
  GitLab → Ezarpenak → *CI/CD → Variables*: `GITHUB_TOKEN` (GitHub PAT `repo` esparrurekin, maskaratua).
  Sekretu bat falta bada, ispilua abisu batekin saltatzen da (CIk ez du huts egiten).
- **Egiaztatzea:** egin commit alde batean, begira beste aldearen ekintza/pipelinea eta
  konparatu SHAa (`git ls-remote https://github.com/…` vs `…gitlab.com/…`).
  Release honen egiaztapen-erregistroa: `docs/MIRROR_VERIFICACION.md`.

## 10. Ariketak 🧪 (praktikatzeko)

1. Zerrendatu dena eta zenbatu zenbat ospitale publiko dauden (`--categoria "Hospital público"`).
2. Bilatu Getafeko Unibertsitate Ospitalearen telefonoa (`--telefono 91683` / `--buscar Getafe`).
3. Bilatu `maranon` eta `nino` ñ gabe. Funtzionatzen du? Zergatik?
4. Esportatu ospitale pribatuak VCFra eta inportatu mugikorrera.
5. Gehitu praktika-ospitale bat (99 id) eta bilatu; gero ezabatu.
6. Egin proba-commit bat GitLaben bakarrik eta egiaztatu GitHubera bere kabuz iristen den.
7. Exekutatu `--buscar zzzznoexiste`: 1 kodearekin ateratzen da. Erabili script bateko `if` batean.

## 11. Arazoen konponbidea 🔧

| Sintoma | Konponbidea |
|---|---|
| «java: command not found» | Instalatu JDK bat (`default-jdk`) edo erabili `.jar` instalatutako Java ≥17 edozeinekin. |
| «no se encontró datos_contactos.csv» | Utzi CSV exekutagarriaren/jarraren ondoan, edo pasa `--csv bidea`. Abiarazleak aurkitzen du. |
| Emaitzarik ez | Probatu hitz laburragoa eta azenturik gabe: `--buscar maranon`. |
| `.exe`k ez du irekitzen | Windows 10/11 behar duzu (win-x64). Konpilatzeko, instalatu .NET SDK 10 eta erabili `buscar-hospitales.cmd`. |
| Datu bat webgunean aldatu da | Editatu `datos_contactos.csv` (6. §), gorde UTF-8n eta egin commit `scripts/mirror_push.sh`ekin. |
| Larrialdia? | Deitu **112** telefonora. Hitzordu eta osasun-informazio orokorrerako, **012**. |

## 12. Pribatutasuna eta erabilera ona

Webgune ofizialetan argitaratutako kargu publikoak (zuzendaritza/pazienteen arreta) eta
zentralita/zerbitzu telefonoak baino ez daude. Akatsen bat antzematen baduzu (adibidez,
telefono berria), zuzendu errenkada `fuente` zutabean URLa ofizialarekin jarriz eta igo:
ispiluak GitHubera eta GitLabera hedatuko du.
