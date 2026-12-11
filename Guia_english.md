# Teaching guide — Yellow Pages of the Hospitals of Madrid

Step-by-step guide for beginners. You will find exercises 🧪 and a troubleshooting
section 🔧 at the end. Other versions: [Español](Guia_espanol.md) ·
[Euskera](Guia_euskera.md) · [Bable](Guia_bable.md).

---

## 1. What is this program?

It is a **console phone book** for Madrid hospitals. Instead of opening dozens of
web pages, you type a word (`La Paz`, `privado`, `Getafe`, a phone number…) and it
instantly shows: hospital, reference person and role, phone, email, address, website,
opening hours, notes and source.

- It works **offline**: the data lives in `datos_contactos.csv` (46 records: public
  SERMAS hospitals, the publicly-funded Fundación Jiménez Díaz, the main private
  hospitals and the 112/012 numbers; checked at comunidad.madrid on 2026-12-11).
- There are **two twin versions**: Java for Linux and .NET (C#) for Windows, with the
  same commands. Read your system's section.
- ⚠️ Data is **public and indicative**. Before any official procedure, confirm it at
  [comunidad.madrid/servicios/salud](https://www.comunidad.madrid/servicios/salud) and on
  each centre's official page (`comunidad.madrid/centros/...`). Never put private data in the CSV.
- **Reference persons:** for privacy, and because management rotates, this program does
  not invent managers' names. Each record lists **Gerencia / Atención al Paciente**
  (hospital management) with the official switchboard; the current named person is in
  the centre's official organisation chart/web page. Find them with `--persona Gerencia`
  or `--persona "Atención al Paciente"`. “All hospitals” = all public SERMAS hospitals +
  the main private hospitals with emergency departments; if a small centre or a recent
  opening is missing, add it yourself in a minute (§6).

## 2. Requirements

| | Linux (Java) | Windows (.NET) |
|---|---|---|
| You need | Java 17 or later (`java -version`) | Windows 10/11. With the release `.exe`, **nothing else**. To build: .NET SDK 10 |
| To build | `javac` (included in the JDK) | `dotnet` in the terminal |

Don't know if you have Java? Open a terminal and type `java -version`. If it says
“command not found”, install `default-jdk` (Ubuntu/Debian: `sudo apt install default-jdk`)
or run the release `.jar` with any installed Java ≥17.

## 3. Installation

### Option A — downloaded release (easiest)
1. Download the release ZIP (`PaginasAmarillasHospitalesMadrid-v1.0.0.zip`).
2. Unzip it anywhere (e.g. `~/Documentos/paginas-amarillas-hospitales-madrid`).
3. **Important:** keep `datos_contactos.csv` next to the executables (already done).

### Option B — from source (GitHub/GitLab)
```bash
git clone https://github.com/BENDER35/paginas-amarillas-hospitales-madrid.git
cd paginas-amarillas-hospitales-madrid
bash scripts/compilar.sh        # builds dist/*.jar and the Windows .exe
```

## 4. Use on Linux (Java)

```bash
./paginas-amarillas-hospitales-madrid.sh                  # interactive menu
./paginas-amarillas-hospitales-madrid.sh --listar         # show all 46 records
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz"
./paginas-amarillas-hospitales-madrid.sh --persona Gerencia
./paginas-amarillas-hospitales-madrid.sh --categoria Privado
./paginas-amarillas-hospitales-madrid.sh --telefono 91727
./paginas-amarillas-hospitales-madrid.sh --detalle 5      # Gregorio Marañón
```
Without the launcher: `javac -encoding UTF-8 -d java java/PaginasAmarillasHospitalesMadrid.java`, then
`java -cp java PaginasAmarillasHospitalesMadrid --buscar maranon`.
With the jar: `java -jar dist/PaginasAmarillasHospitalesMadrid.jar --listar`.

## 5. Use on Windows (.NET)

```bat
buscar-hospitales.cmd                              :: interactive menu
buscar-hospitales.cmd --buscar "La Paz"
buscar-hospitales.ps1 --persona Gerencia           :: from PowerShell
PaginasAmarillasHospitalesMadrid.exe --listar      :: release executable
```
From source: open a terminal in `dotnet\PaginasAmarillasHospitalesMadrid` and run
`dotnet run -- --buscar maranon`.

## 6. Understanding and editing the data (datos_contactos.csv)

Each line is a record; columns are separated by `;` (semicolon), like this:
```
id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente
3;Hospital Universitario La Paz;Hospital público;Hospital público SERMAS;Gerencia / Atención al Paciente;Dirección del hospital;91 727 70 00;—;Paseo de la Castellana 261, 28046 Madrid;https://www.comunidad.madrid/centros/hospital-universitario-paz;24 h urgencias;Centralita 91 727 70 00;comunidad.madrid — Hospital Universitario La Paz (consultado 2026-12-11)
```
To add a hospital: copy a line, change the `id` to a new one (47, 48…), fill in the
fields (person = public role, e.g. `Gerencia / Atención al Paciente`), put the official
URL in `fuente` and save as **UTF-8**. Do not use `;` inside a field; use commas.
It becomes searchable instantly.

Trick: search **ignores case, accents and ñ**: `maranon` = `Marañón`,
`jimenez` = `Jiménez Díaz`, `nino` = `Niño Jesús`.

## 7. Exporting results

```bash
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz" --exportar json resultados.json
./paginas-amarillas-hospitales-madrid.sh --categoria Privado --exportar vcf privados.vcf
buscar-hospitales.cmd --exportar csv todos.csv
```
Formats: `txt` (records), `csv` (spreadsheet), `json` (for other apps) and `vcf`
(cards you import into your phone/address book). If you give a filter first, only that
filter is exported.

## 8. Checking it works

```bash
./paginas-amarillas-hospitales-madrid.sh --probar     # quick built-in test
bash tests/probar.sh                                  # full Java + .NET suite
```
It must end with `RESULTADO: TODO CORRECTO ✔`. On Windows the `.exe` also has
`--probar` (additionally verified by running the Windows binary under Wine).

## 9. GitHub ⇄ GitLab: automatic bidirectional mirror

The project lives in two places at once and **they sync themselves**:
GitHub (`BENDER35/paginas-amarillas-hospitales-madrid`) and GitLab
(`BENDER_5000/paginas-amarillas-hospitales-madrid`).

- **Automatic in the cloud:** a push to GitHub triggers `.github/workflows/mirror-a-gitlab.yml`
  (uses the `GITLAB_MIRROR_TOKEN` secret) and a push to GitLab triggers the
  `mirror-a-github` job in `.gitlab-ci.yml` (uses the `GITHUB_TOKEN` variable).
  Both run `git push --mirror`: they copy branches and tags **without creating
  commits**, so no infinite loops (the other side already has that commit).
  In addition, `.github/workflows/espejo-gitlab-a-github-programado.yml` runs every
  15 minutes and mirrors onto GitHub whatever GitLab is ahead with (fast-forward only;
  if diverged, it touches nothing). This keeps the mirror working even if the GitLab
  CI runner quota is exhausted.
- **On your computer:** `bash scripts/mirror_push.sh` (push to both) and
  `bash scripts/mirror_sync.sh` (bidirectional: if one side is ahead it pushes to the
  other; if both have new commits it merges them and pushes the result).
- **Setting up a fresh clone:** add both remotes and the secrets:
  ```bash
  git remote add origin https://github.com/BENDER35/paginas-amarillas-hospitales-madrid.git
  git remote add gitlab https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid.git
  ```
  GitHub → Settings → *Secrets and variables → Actions*: `GITLAB_MIRROR_TOKEN`
  (GitLab token with `api`/`write_repository` permission).
  GitLab → Settings → *CI/CD → Variables*: `GITHUB_TOKEN` (GitHub PAT with `repo` scope, masked).
  If a secret is missing, the mirror is skipped with a warning (CI does not fail).
- **Verifying:** commit on one side, watch the other side's action/pipeline and compare
  the SHA (`git ls-remote https://github.com/…` vs `…gitlab.com/…`). Verification log
  for this release: `docs/MIRROR_VERIFICACION.md`.

## 10. Exercises 🧪 (to practise)

1. List everything and count the public hospitals (`--categoria "Hospital público"`).
2. Find the phone of Hospital Universitario de Getafe (`--telefono 91683` / `--buscar Getafe`).
3. Search `maranon` and `nino` without ñ. Does it work? Why?
4. Export the private hospitals to VCF and import them into your phone.
5. Add a practice hospital (id 99) and search for it; then delete it.
6. Make a test commit only on GitLab and check it arrives on GitHub by itself.
7. Run `--buscar zzzznoexiste`: it exits with code 1. Use it in a script `if`.

## 11. Troubleshooting 🔧

| Symptom | Solution |
|---|---|
| “java: command not found” | Install a JDK (`default-jdk`) or use the `.jar` with any installed Java ≥17. |
| “no se encontró datos_contactos.csv” | Keep the CSV next to the executable/jar, or pass `--csv path`. The launcher finds it for you. |
| No results | Try a shorter, accent-free word: `--buscar maranon`. |
| The `.exe` does not open | You need Windows 10/11 (win-x64). To build, install the .NET SDK 10 and use `buscar-hospitales.cmd`. |
| A value changed on the web | Edit `datos_contactos.csv` (§6), save as UTF-8 and commit with `scripts/mirror_push.sh`. |
| Emergency? | Call **112**. For appointments and general health information, **012**. |

## 12. Privacy and good use

Only public roles (management/patient care) and switchboard/service numbers published
on official websites are included. If you spot an error (e.g. a new phone number),
fix the row with the official URL in `fuente` and push it: the mirror will propagate
it to GitHub and GitLab.
