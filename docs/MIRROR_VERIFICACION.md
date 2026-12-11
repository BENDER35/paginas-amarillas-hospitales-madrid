# Verificación del espejo bidireccional GitHub ⇄ GitLab

Proyecto: **Páginas Amarillas de los Hospitales de Madrid**
GitHub: https://github.com/BENDER35/paginas-amarillas-hospitales-madrid ·
GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-hospitales-madrid

(Registro en curso durante la publicación de la v1.0.0; se completa con los SHA,
runs y pipelines reales al terminar las pruebas de espejo.)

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
