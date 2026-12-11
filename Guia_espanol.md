# Guía didáctica — Páginas Amarillas de los Hospitales de Madrid

Guía paso a paso, para personas que empiezan. Al final tienes ejercicios 🧪 y un
solucionador de problemas 🔧. Otras versiones: [English](Guia_english.md) ·
[Euskera](Guia_euskera.md) · [Bable](Guia_bable.md).

---

## 1. ¿Qué es este programa?

Es una **agenda telefónica de consola** de los hospitales de Madrid. En vez de abrir
decenas de páginas web, escribes una palabra (`La Paz`, `privado`, `Getafe`, un teléfono…)
y te muestra al instante: hospital, persona de referencia y cargo, teléfono,
e-mail, dirección, web, horario, notas y fuente.

- Funciona **sin internet**: los datos van en el fichero `datos_contactos.csv`
  (46 fichas: hospitales públicos SERMAS, Fundación Jiménez Díaz concertada,
  principales privados y teléfonos 112/012; consultados en comunidad.madrid el 2026-12-11).
- Hay **dos versiones gemelas**: Java para Linux y .NET (C#) para Windows, con las
  mismas órdenes. Lee la sección de tu sistema.
- ⚠️ Son datos **públicos y orientativos**. Antes de un trámite oficial, confírmalos en
  [comunidad.madrid/servicios/salud](https://www.comunidad.madrid/servicios/salud) y en la
  ficha oficial de cada centro (`comunidad.madrid/centros/...`). Nunca metas datos privados en el CSV.
- **Personas de referencia:** por privacidad y porque la gerencia rota, este programa no
  inventa nombres de directivos. Cada ficha indica como referencia a la
  **Gerencia / Atención al Paciente** (Dirección del hospital) con la centralita oficial;
  el nombre concreto y actualizado se consulta en el organigrama de la web/ficha oficial
  del centro. Localízalos con `--persona Gerencia` o `--persona "Atención al Paciente"`.
  «Todos los hospitales» = todos los hospitales públicos de la red SERMAS + los privados
  principales con urgencias conocidos; si falta algún centro pequeño o una apertura
  reciente, añádelo tú mismo en 1 minuto (§6).

## 2. Requisitos

| | Linux (Java) | Windows (.NET) |
|---|---|---|
| Necesitas | Java 17 o posterior (`java -version`) | Windows 10/11. Si usas el `.exe` de la release, **nada más**. Si compilas, .NET SDK 10 |
| Para compilar | `javac` (incluido en el JDK) | `dotnet` en la terminal |

¿No sabes si tienes Java? Abre una terminal y escribe `java -version`. Si sale
«command not found», instala el paquete `default-jdk` (Ubuntu/Debian:
`sudo apt install default-jdk`) o usa el `.jar` de la release con cualquier Java ≥17.

## 3. Instalación

### Opción A — release descargada (lo más fácil)
1. Descarga el ZIP de la release (`PaginasAmarillasHospitalesMadrid-v1.0.0.zip`).
2. Descomprímelo donde quieras (p. ej. `~/Documentos/paginas-amarillas-hospitales-madrid`).
3. **Importante:** deja `datos_contactos.csv` junto a los ejecutables (ya viene así).

### Opción B — desde el código (GitHub/GitLab)
```bash
git clone https://github.com/BENDER35/paginas-amarillas-hospitales-madrid.git
cd paginas-amarillas-hospitales-madrid
bash scripts/compilar.sh        # crea dist/*.jar y el .exe de Windows
```

## 4. Uso en Linux (Java)

```bash
./paginas-amarillas-hospitales-madrid.sh                  # menú interactivo
./paginas-amarillas-hospitales-madrid.sh --listar         # ver las 46 fichas
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz"
./paginas-amarillas-hospitales-madrid.sh --persona Gerencia
./paginas-amarillas-hospitales-madrid.sh --categoria Privado
./paginas-amarillas-hospitales-madrid.sh --telefono 91727
./paginas-amarillas-hospitales-madrid.sh --detalle 5      # Gregorio Marañón
```
Sin lanzador: `javac -encoding UTF-8 -d java java/PaginasAmarillasHospitalesMadrid.java` y luego
`java -cp java PaginasAmarillasHospitalesMadrid --buscar maranon`.
Con el jar: `java -jar dist/PaginasAmarillasHospitalesMadrid.jar --listar`.

## 5. Uso en Windows (.NET)

```bat
buscar-hospitales.cmd                              :: menú interactivo
buscar-hospitales.cmd --buscar "La Paz"
buscar-hospitales.ps1 --persona Gerencia           :: desde PowerShell
PaginasAmarillasHospitalesMadrid.exe --listar      :: ejecutable de la release
```
Desde el código: abre una terminal en `dotnet\PaginasAmarillasHospitalesMadrid` y ejecuta
`dotnet run -- --buscar maranon`.

## 6. Entender y editar los datos (datos_contactos.csv)

Cada línea es una ficha; las columnas van separadas por `;` (punto y coma), así:
```
id;nombre;tipo;categoria;persona_referencia;cargo;telefono;email;direccion;web;horario;notas;fuente
3;Hospital Universitario La Paz;Hospital público;Hospital público SERMAS;Gerencia / Atención al Paciente;Dirección del hospital;91 727 70 00;—;Paseo de la Castellana 261, 28046 Madrid;https://www.comunidad.madrid/centros/hospital-universitario-paz;24 h urgencias;Centralita 91 727 70 00;comunidad.madrid — Hospital Universitario La Paz (consultado 2026-12-11)
```
Para añadir un hospital: copia una línea, cambia el `id` por uno nuevo (47, 48…),
rellena los campos (persona = cargo público, p. ej. `Gerencia / Atención al Paciente`),
pon la URL oficial en `fuente` y guarda **en UTF-8**. No uses `;` dentro de un campo;
usa comas. Al instante podrás buscarlo.

Truco: la búsqueda **ignora mayúsculas, acentos y la ñ**: `maranon` = `Marañón`,
`jimenez` = `Jiménez Díaz`, `nino` = `Niño Jesús`.

## 7. Exportar resultados

```bash
./paginas-amarillas-hospitales-madrid.sh --buscar "La Paz" --exportar json resultados.json
./paginas-amarillas-hospitales-madrid.sh --categoria Privado --exportar vcf privados.vcf
buscar-hospitales.cmd --exportar csv todos.csv
```
Formatos: `txt` (fichas), `csv` (hoja de cálculo), `json` (para otras apps) y
`vcf` (tarjetas que se importan en el móvil/libreta de direcciones). Si pones
primero un filtro, se exporta solo ese filtro.

## 8. Probar que funciona

```bash
./paginas-amarillas-hospitales-madrid.sh --probar     # prueba interna rápida
bash tests/probar.sh                                  # batería completa Java + .NET
```
Debe terminar en `RESULTADO: TODO CORRECTO ✔`. En Windows, el `.exe` también trae
`--probar` (verificado además ejecutando el binario de Windows con Wine).

## 9. GitHub ⇄ GitLab: espejo bidireccional automático

El proyecto vive en dos sitios a la vez y **se sincronizan solos**:
GitHub (`BENDER35/paginas-amarillas-hospitales-madrid`) y GitLab
(`BENDER_5000/paginas-amarillas-hospitales-madrid`).

- **Automático en la nube:** un push a GitHub dispara `.github/workflows/mirror-a-gitlab.yml`
  (usa el secreto `GITLAB_MIRROR_TOKEN`) y un push a GitLab dispara el job
  `mirror-a-github` de `.gitlab-ci.yml` (usa la variable `GITHUB_TOKEN`).
  Ambos hacen `git push --mirror`: copian ramas y tags **sin crear commits**, por eso
  no se forman bucles infinitos (el otro lado ya tiene ese mismo commit).
  Además, `.github/workflows/espejo-gitlab-a-github-programado.yml` se ejecuta cada
  15 minutos y refleja en GitHub lo que GitLab tenga de más (solo fast-forward;
  si hubiera divergencia no toca nada). Así el espejo funciona incluso si la
  cuota de runners de GitLab CI está agotada.
- **En tu ordenador:** `bash scripts/mirror_push.sh` (subir a ambos) y
  `bash scripts/mirror_sync.sh` (bidireccional: si un lado va por delante empuja al
  otro; si los dos tienen commits nuevos, los fusiona y sube el resultado).
- **Ponerlo en marcha en un clon nuevo:** añade los dos remotos y los secretos:
  ```bash
  git remote add origin https://github.com/BENDER35/paginas-amarillas-hospitales-madrid.git
  git remote add gitlab https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid.git
  ```
  GitHub → Ajustes → *Secrets and variables → Actions*: `GITLAB_MIRROR_TOKEN`
  (token de GitLab con permiso `api`/`write_repository`).
  GitLab → Ajustes → *CI/CD → Variables*: `GITHUB_TOKEN` (PAT de GitHub con scope `repo`, enmascarada).
  Si un secreto falta, el espejo se omite con un aviso (la CI no falla).
- **Verificar:** haz un commit en un lado, mira la acción/pipeline del otro y compara
  el SHA (`git ls-remote https://github.com/…` vs `…gitlab.com/…`). Registro de la
  verificación de esta release: `docs/MIRROR_VERIFICACION.md`.

## 10. Ejercicios 🧪 (para practicar)

1. Lista todo y cuenta cuántos hospitales públicos hay (`--categoria "Hospital público"`).
2. Busca el teléfono del Hospital Universitario de Getafe (`--telefono 91683` / `--buscar Getafe`).
3. Busca `maranon` y `nino` sin ñ. ¿Funciona? ¿Por qué?
4. Exporta los hospitales privados a VCF e impórtalos en tu móvil.
5. Añade un hospital de prácticas (id 99) y búscalo; luego bórralo.
6. Haz un commit de prueba solo en GitLab y comprueba que llega a GitHub solo.
7. Ejecuta `--buscar zzzznoexiste`: sale código 1. Úsalo en un `if` de un script.

## 11. Solucionador de problemas 🔧

| Síntoma | Solución |
|---|---|
| «java: command not found» | Instala un JDK (`default-jdk`) o usa el `.jar` con cualquier Java ≥17 instalado. |
| «no se encontró datos_contactos.csv» | Deja el CSV junto al ejecutable/jar, o pasa `--csv ruta`. El lanzador ya lo localiza. |
| Sin resultados | Prueba una palabra más corta y sin acentos: `--buscar maranon`. |
| El `.exe` no abre | Necesitas Windows 10/11 (win-x64). Para compilar, instala el .NET SDK 10 y usa `buscar-hospitales.cmd`. |
| Un dato cambió en la web | Edita `datos_contactos.csv` (§6), guarda en UTF-8 y haz commit con `scripts/mirror_push.sh`. |
| ¿Emergencia? | Llama al **112**. Para cita e información sanitaria general, **012**. |

## 12. Privacidad y buen uso

Solo hay cargos públicos (gerencia/atención al paciente) y teléfonos de
centralita/servicio publicados en las webs oficiales. Si detectas un error (por
ejemplo, un teléfono nuevo), corrige la fila con la URL oficial en `fuente` y
súbelo: el espejo lo propagará a GitHub y GitLab.
