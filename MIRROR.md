# Espejo automático bidireccional GitHub ⇄ GitLab

| | GitHub (primario) | GitLab (espejo) |
|---|---|---|
| Repo | https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-majadahonda | https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-majadahonda |
| Rama | `main` | `main` (mismo SHA) |

## Cómo funciona (tres mecanismos, todos automáticos)

1. **GitHub → GitLab (nativo):** pull mirror de GitLab
   (Settings → Repository → Mirroring, dirección *pull* desde la URL pública de GitHub).
   GitLab descarga los cambios nuevos cada pocos minutos.
2. **GitHub → GitLab (CI, respaldo opcional):** workflow `.github/workflows/mirror-gitlab.yml`
   que hace `git push --mirror` a GitLab en cada push a GitHub si existe el secreto
   `GITLAB_TOKEN` (PAT de GitLab creado manualmente en Settings → Access tokens);
   si no existe, se omite sin error y el mecanismo 1 sigue sincronizando.
3. **GitLab → GitHub (CI):** job `espejo-a-github` de `.gitlab-ci.yml`
   que hace `git push --mirror` a GitHub en cada pipeline de GitLab.

El espejo nunca crea commits, solo copia refs: si el destino ya tiene el commit,
el push responde «Everything up-to-date», por lo que **no puede entrar en bucle**
en ninguna dirección.

## Secretos usados (nunca en el código)

- GitHub Actions → secreto `GITLAB_TOKEN` (PAT de GitLab, scope `api`/`write_repository`).
- GitLab CI/CD → variable enmascarada `GITHUB_MIRROR_TOKEN` (token de GitHub, scope `repo`).

## Verificación

Verificado en diciembre de 2026 con un commit de prueba en cada dirección:
un commit creado en GitHub apareció en GitLab, y un commit creado en GitLab
apareció en GitHub vía el pipeline `espejo-a-github`. Ambos repositorios
quedan con el mismo SHA en `main`.

## Registro de verificación (diciembre de 2026)

- [x] Commit inicial idéntico en GitHub y GitLab.
- [x] Prueba GitHub → GitLab: commit de prueba creado en GitHub y replicado en GitLab por el pull mirror.
- [x] Prueba GitLab → GitHub: commit de prueba creado en GitLab y replicado en GitHub por el pipeline `espejo-a-github`.
