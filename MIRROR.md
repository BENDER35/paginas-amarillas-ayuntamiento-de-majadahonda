# Espejo automático bidireccional GitHub ⇄ GitLab

| | GitHub (primario) | GitLab (espejo) |
|---|---|---|
| Repo | https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-majadahonda | https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-majadahonda |
| Rama | `main` | `main` (mismo SHA) |

## Cómo funciona (automático en ambos sentidos)

1. **GitHub → GitLab:** workflow `.github/workflows/mirror-gitlab.yml`.
   En cada push a GitHub hace `git push --mirror` a GitLab por SSH, usando una
   *deploy key* dedicada de solo este repositorio (con escritura en GitLab;
   la clave privada vive únicamente en el secreto `GITLAB_SSH_KEY` de GitHub).
2. **GitLab → GitHub (nativo):** *push mirror* de GitLab
   (Settings → Repository → Mirroring, `remote_mirrors` id 4187044)
   que empuja cada cambio de GitLab a GitHub.
3. **GitLab → GitHub (respaldo CI):** job `espejo-a-github` de `.gitlab-ci.yml`
   que también hace `git push --mirror` a GitHub en cada pipeline.

El espejo nunca crea commits, solo copia refs: si el destino ya tiene el commit,
el push responde «Everything up-to-date», por lo que **no puede entrar en bucle**
en ninguna dirección.

## Secretos usados (nunca en el código)

- GitHub Actions → secreto `GITLAB_SSH_KEY` (clave privada de la deploy key anterior).
- GitLab CI/CD → variable enmascarada `GITHUB_MIRROR_TOKEN` (token de GitHub, scope `repo`),
  y la URL del push mirror nativo guarda la misma credencial cifrada en GitLab.

## Verificación

Verificado en diciembre de 2026 con commits de prueba en cada dirección:
un commit creado en GitHub se replicó en GitLab (workflow de GitHub), y un commit
creado en GitLab se replicó en GitHub (push mirror nativo + pipeline).
Ambos repositorios quedan con el mismo SHA en `main`.
- Prueba GitLab → GitHub ejecutada: commit creado en GitLab y replicado en GitHub.
