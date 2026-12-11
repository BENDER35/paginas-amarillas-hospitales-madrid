# Guía didáctica — Páxines Amarilles de los Hospitales de Madrid

Guía pasu a pasu, pa persones que empiecen. Al final tienes exercicios 🧪 y un
solucionador de problemes 🔧. Otres versiones: [Español](Guia_espanol.md) ·
[English](Guia_english.md) · [Euskera](Guia_euskera.md).

---

## 1. ¿Qué ye esti programa?

Ye una **axenda telefónica de consola** de los hospitales de Madrid. En cuenta de
abrir docenes de páxines web, escribes una pallabra (`La Paz`, `privado`, `Getafe`,
un númberu de telefónu…) y amúesate al instante: hospital, persona de referencia y
cargu, telefónu, email, direición, web, horariu, notes y fonte.

- Funciona **sin internet**: los datos van nel ficheru `datos_contactos.csv`
  (46 fiches: hospitales públicos SERMAS, Fundación Jiménez Díaz alcordada,
  principales priváos y teléfonos 112/012; consultaos en comunidad.madrid el 2026-12-11).
- Hay **dos versiones ximielgues**: Java pa Linux y .NET (C#) pa Windows, coles
  mesmes órdenes. Lee la sección del to sistema.
- ⚠️ Son datos **públicos y orientativos**. Enantes d'un trámite oficial, confírmalos
  en [comunidad.madrid/servicios/salud](https://www.comunidad.madrid/servicios/salud) y na
  ficha oficial de cada centru (`comunidad.madrid/centros/...`). Nunca metas datos privaos nel CSV.
- **Persones de referencia:** por privacidá y porque la xerencia rota, esti programa
  nun inventa nomes de directivos. Cada ficha indica como referencia a la
  **Gerencia / Atención al Paciente** (Dirección del hospital) cola centralina oficial;
  el nome concretu y anováu consúltase nel organigrama de la web/ficha oficial del centru.
Localízalos con `--persona Gerencia` o `--persona "Atención al Paciente"`.
«Tolos hospitales» = tolos hospitales públicos de la rede SERMAS + los priváos principales
con urxencies; si falta dalgún centru pequeñu o una apertura reciente, añádelu tu mesmu
en 1 minutu (§6).

## 2. Requisitos

| | Linux (Java) | Windows (.NET) |
|---|---|---|
| Necesites | Java 17 o posterior (`java -version`) | Windows 10/11. Si uses el `.exe` de la release, **nada más**. Si compiles, .NET SDK 10 |
| Pa compilar | `javac` (incluyíu nel JDK) | `dotnet` na terminal |

¿Nun sabes si tienes Java? Abri una terminal y escribe `java -version`. Si sale
«command not found», instala'l paquete `default-jdk` (Ubuntu/Debian:
`sudo apt install default-jdk`) o usa'l `.jar` de la release con cualquier Java ≥17.

## 3. Instalación

### Opción A — release descargada (lo más fácil)
1. Descarga'l ZIP de la release (`PaginasAmarillasHospitalesMadrid-v1.0.0.zip`).
2. Descomprímlu onde quieras (p. ex. `~/Documentos/paginas-amarillas-hospitales-madrid`).
3. **Importante:** dexa `datos_contactos.csv` xunto a los executables (ya vien asina).

### Opción B — dende'l códigu (GitHub/GitLab)
```bash
git clone https://github.com/BENDER35/paginas-amarillas-hospitales-madrid.git
cd paginas-amarillas-hospitales-madrid
bash scripts/compilar.sh        # crea dist/*.jar y el .exe de Windows
```

## 4. Usu en Linux (Java)

```bash
./paginas-amarillas-hospitales-madrid.sh                  # menú interactivu
./paginas-amarillas-hospitales-madrid.sh --listar         # ver les 46 fiches
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz"
./paginas-amarillas-hospitales-madrid.sh --persona Gerencia
./paginas-amarillas-hospitales-madrid.sh --categoria Privado
./paginas-amarillas-hospitales-madrid.sh --telefono 91727
./paginas-amarillas-hospitales-madrid.sh --detalle 5      # Gregorio Marañón
```
Sin lanzador: `javac -encoding UTF-8 -d java java/PaginasAmarillasHospitalesMadrid.java` y depués
`java -cp java PaginasAmarillasHospitalesMadrid --buscar maranon`.
Col jar: `java -jar dist/PaginasAmarillasHospitalesMadrid.jar --listar`.

## 5. Usu en Windows (.NET)

```bat
buscar-hospitales.cmd                              :: menú interactivu
buscar-hospitales.cmd --buscar "La Paz"
buscar-hospitales.ps1 --persona Gerencia           :: dende PowerShell
PaginasAmarillasHospitalesMadrid.exe --listar      :: executable de la release
```
Dende'l códigu: abri una terminal en `dotnet\PaginasAmarillasHospitalesMadrid` y executa
`dotnet run -- --buscar maranon`.

## 6. Entender y editar los datos (datos_contactos.csv)

Cada llinia ye una ficha; les columnes van dixebraes por `;` (puntu y coma), asina:
```
id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente
3;Hospital Universitario La Paz;Hospital público;Hospital público SERMAS;Gerencia / Atención al Paciente;Dirección del hospital;91 727 70 00;—;Paseo de la Castellana 261, 28046 Madrid;https://www.comunidad.madrid/centros/hospital-universitario-paz;24 h urgencias;Centralita 91 727 70 00;comunidad.madrid — Hospital Universitario La Paz (consultado 2026-12-11)
```
Pa añadir un hospital: copia una llinia, camuda'l `id` por unu nuevu (47, 48…),
rellena los campos (persona = cargu públicu, p. ex. `Gerencia / Atención al Paciente`),
pon la URL oficial en `fuente` y guarda **en UTF-8**. Nun uses `;` dientro d'un campu;
usa comes. Al instante podrás buscalu.

Trucu: la busca **ignora mayúscules, acentos y la ñ**: `maranon` = `Marañón`,
`jimenez` = `Jiménez Díaz`, `nino` = `Niño Jesús`.

## 7. Exportar resultaos

```bash
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz" --exportar json resultados.json
./paginas-amarillas-hospitales-madrid.sh --categoria Privado --exportar vcf privados.vcf
buscar-hospitales.cmd --exportar csv todos.csv
```
Formatos: `txt` (fiches), `csv` (fueya de cálculu), `json` (pa otres apps) y
`vcf` (tarxetes que s'importen nel móvil/llibreta de direiciones). Si pones
primero un filtru, espórtase namás esi filtru.

## 8. Probar que funciona

```bash
./paginas-amarillas-hospitales-madrid.sh --probar     # prueba interna rápida
bash tests/probar.sh                                  # batería completa Java + .NET
```
Debe terminar en `RESULTADO: TODO CORRECTO ✔`. En Windows, el `.exe` tamién trayi
`--probar` (verificáu amás executando'l binariu de Windows con Wine).

## 9. GitHub ⇄ GitLab: espeyu bidireccional automáticu

El proyeutu vive en dos sitios a la vez y **sincronícense solos**:
GitHub (`BENDER35/paginas-amarillas-hospitales-madrid`) y GitLab
(`BENDER_5000/paginas-amarillas-hospitales-madrid`).

- **Automáticu na nube:** un push a GitHub dispárala `.github/workflows/mirror-a-gitlab.yml`
  (usa'l secretu `GITLAB_MIRROR_TOKEN`) y un push a GitLab dispárala'l trabayu
  `mirror-a-github` de `.gitlab-ci.yml` (usa la variable `GITHUB_TOKEN`).
  Dambos faen `git push --mirror`: copien cañes y etiquetes **sin crear commits**, por
  eso nun se formen bucles infinitos (l'otru llau yá tien esi mesmu commit).
  Amás, `.github/workflows/espejo-gitlab-a-github-programado.yml` execútase cada
  15 minutos y reflexa en GitHub lo que GitLab tenga de más (solo fast-forward;
  si hubiera diverxencia nun toca nada). Asina l'espeyu funciona mesmo si la
  cuota de runners de GitLab CI ta escosada.
- **Nel to ordenador:** `bash scripts/mirror_push.sh` (xubir a dambos) y
  `bash scripts/mirror_sync.sh` (bidireccional: si un llau va per delantre empuña al
  otru; si los dos tienen commits nuevos, funde y xube el resultáu).
- **Poner en marcha nun clon nuevu:** añade los dos remotos y los secretos:
  ```bash
  git remote add origin https://github.com/BENDER35/paginas-amarillas-hospitales-madrid.git
  git remote add gitlab https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid.git
  ```
  GitHub → Axustes → *Secrets and variables → Actions*: `GITLAB_MIRROR_TOKEN`
  (token de GitLab con permisu `api`/`write_repository`).
  GitLab → Axustes → *CI/CD → Variables*: `GITHUB_TOKEN` (PAT de GitHub con scope `repo`, enmascaráu).
  Si falta un secretu, l'espeyu omítese con un avisu (la CI nun falla).
- **Verificar:** haz un commit nun llau, mira l'aición/pipeline del otru y compara
  el SHA (`git ls-remote https://github.com/…` vs `…gitlab.com/…`). Rexistru de la
  verificación d'esta release: `docs/MIRROR_VERIFICACION.md`.

## 10. Exercicios 🧪 (pa practicar)

1. Lista tou y cuenta cuántos hospitales públicos hai (`--categoria "Hospital público"`).
2. Busca'l telefónu del Hospital Universitario de Getafe (`--telefono 91683` / `--buscar Getafe`).
3. Busca `maranon` y `nino` sin ñ. ¿Funciona? ¿Por qué?
4. Exporta los hospitales priváos a VCF ya impórtalos nel to móvil.
5. Añade un hospital de práutiques (id 99) y búscalu; depués bórralu.
6. Haz un commit de prueba solo en GitLab y comprueba que llega a GitHub solo.
7. Executa `--buscar zzzznoexiste`: sale códigu 1. Úsalu nun `if` d'un script.

## 11. Solucionador de problemes 🔧

| Síntoma | Solución |
|---|---|
| «java: command not found» | Instala un JDK (`default-jdk`) o usa'l `.jar` con cualquier Java ≥17 instaláu. |
| «nun s'atopó datos_contactos.csv» | Dexa'l CSV xunto al executable/jar, o pasa `--csv ruta`. El lanzador yá lo llocaliza. |
| Ensin resultaos | Prueba una pallabra más corta y sin acentos: `--buscar maranon`. |
| El `.exe` nun abre | Necesites Windows 10/11 (win-x64). Pa compilar, instala'l .NET SDK 10 y usa `buscar-hospitales.cmd`. |
| Un dau camudó na web | Edita `datos_contactos.csv` (§6), guarda en UTF-8 y haz commit con `scripts/mirror_push.sh`. |
| ¿Emerxencia? | Llama al **112**. Pa cita ya información sanitaria xeneral, **012**. |

## 12. Privacidá y bon usu

Namás hai cargos públicos (xerencia/atención al paciente) y teléfonos de
centralina/serviciu publicaos nes webs oficiales. Si detectes un error (por
exemplu, un telefónu nuevu), correxi la fila cola URL oficial en `fuente` y
xúbelu: l'espeyu propagarálu a GitHub y GitLab.
