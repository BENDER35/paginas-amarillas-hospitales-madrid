#!/bin/bash
# Empuja la rama actual (y tags) a GitHub (origin) y a GitLab (gitlab).
# Uso: ./scripts/mirror_push.sh [rama]     (por defecto: la rama actual)
set -e
cd "$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
RAMA="${1:-$(git rev-parse --abbrev-ref HEAD)}"
echo "== GitHub (origin) =="; git push origin "$RAMA" --tags
echo "== GitLab (gitlab) =="; git push gitlab "$RAMA" --tags
echo "Mirror push completado: $RAMA en GitHub y GitLab."
