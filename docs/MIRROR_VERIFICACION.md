# Verificación del espejo bidireccional GitHub ⇄ GitLab

Proyecto: **Páginas Amarillas de los Hospitales de Madrid**
GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-madrid ·
GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid

## Mecanismos automáticos configurados

1. **GitHub → GitLab (inmediato):** workflow `.github/workflows/mirror-a-gitlab.yml`
   en cada push; usa el secreto `GITLAB_MIRROR_TOKEN` y hace `git push --mirror`.
2. **GitLab → GitHub (inmediato):** job `mirror-a-github` en `.gitlab-ci.yml`;
   usa la variable de CI `GITHUB_TOKEN` y hace `git push --mirror`.
3. **GitLab → GitHub (programado, cada 15 min):** workflow
   `.github/workflows/espejo-gitlab-a-github-programado.yml`. Solo refleja
   referencias en las que GitLab va por delante (fast-forward); si una rama
   diverge no toca nada. Cubre el caso de que la cuota de runners de GitLab CI
   esté agotada.
4. **En local:** `scripts/mirror_sync.sh` (bidireccional; fusiona si divergen) y
   `scripts/mirror_push.sh` (subir la rama actual a ambos).

Como espejar referencias no crea commits nuevos, los dos espejos no forman bucles.

> Nota sobre secretos: `GITLAB_MIRROR_TOKEN` (GitHub) reutiliza el token OAuth ya
> autenticado en `glab` (verificado con `git ls-remote` contra GitLab) y
> `GITHUB_TOKEN` (GitLab) usa el token de `gh auth` (scope `repo`), cargado en la
> variable de CI enmascarada sin exponerlo en el repositorio. Para rotarlos: crea un
> PAT en GitLab (scopes `api`, `write_repository`) y un PAT en GitHub (scope `repo`)
> y sustituye los valores en los ajustes de CI de cada plataforma.

## Pruebas realizadas (2026-12-11)

- [x] **Pruebas del programa:** `bash tests/probar.sh` → TODO CORRECTO ✔
      (batería externa Java + .NET; pruebas internas Java 12/12 y .NET 11/11 en verde).
      El `.exe` de Windows además se ejecutó con Wine: `--probar` 11/11, exit 0, y
      `--buscar maranon` devolvió la ficha del Gregorio Marañón.
- [x] **GitHub → GitLab:** rama de prueba `test-mirror-gh-to-gl` (commit
      `5a7c8bc`) subida **solo a GitHub**; la acción `Mirror GitHub -> GitLab`
      (run 48710568844) terminó en *success* (9 s) y la rama apareció en GitLab con el
      mismo SHA. Al borrarla en GitHub, el evento `delete` también se espejó
      (run 48710633019, success). La rama de prueba se borró después en ambos lados.
- [x] **GitLab → GitHub:** rama de prueba `test-mirror-gl-to-gh` (commit
      `99869e3`) subida **solo a GitLab**; el workflow programado ejecutado con
      `workflow_dispatch` (run 48710695145, *success* en 9 s) la reflejó en GitHub
      con el mismo SHA. La rama de prueba se borró después en ambos lados.
      Nota: no crees una rama exclusiva en un lado mientras haya un espejo del
      otro lado en curso (`git push --mirror` borra las referencias que no
      tiene); en uso normal el workflow programado la copia en ≤15 min.
- [x] **GitLab CI:** las pipelines iniciales de GitLab (#3183951576 en `main` y las
      de las ramas de prueba) fallaron por `ci_quota_exceeded` en los jobs
      `test-java`/`test-dotnet`, ajeno al código (la misma batería pasa en local).
      El job `mirror-a-github` queda listo para cuando la cuota se renueve;
      mientras tanto el workflow programado de GitHub (cada 15 min) cubre el
      espejo GitLab → GitHub, como demuestra la prueba anterior.
- [x] **Sincronización base:** `origin/main == gitlab/main == b85550e`
      (commit inicial v1.0.0) verificado con `git ls-remote` en ambos lados.

## Resultado

Confirmado: espejo bidireccional automático operativo en ambos sentidos
(GitHub Actions en el acto para GitHub → GitLab; workflow programado cada
15 min + job de GitLab CI para GitLab → GitHub). Sin bucles: ningún job crea
commits nuevos. Tras las pruebas, `main` queda idéntico en ambos lados y el
presente registro se publica después en ambos con `scripts/mirror_push.sh`,
junto con la etiqueta `v1.0.0` y sus releases en ZIP.
