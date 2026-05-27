#!/usr/bin/env sh
set -eu

usage() {
  cat <<'EOF'
Uso:
  ./scripts/prepare-integration-branch.sh <source-branch> [target-branch]

Ejemplos:
  ./scripts/prepare-integration-branch.sh fix/reporte-16-17
  ./scripts/prepare-integration-branch.sh feat/trading-stats-oper-cedis main

Que hace:
  1. trae origin/<source> y origin/<target>
  2. crea una rama local de integracion desde origin/<target>
  3. cherry-pickea los commits unicos de <source> sobre la rama de integracion

Resultado:
  - se preserva el Author original de cada commit
  - el Committer pasa a ser quien integra
EOF
}

if [ "${1:-}" = "" ]; then
  usage
  exit 1
fi

SOURCE_BRANCH="$1"
TARGET_BRANCH="${2:-Pro}"
REMOTE="${REMOTE:-origin}"
SOURCE_REF="${REMOTE}/${SOURCE_BRANCH}"
TARGET_REF="${REMOTE}/${TARGET_BRANCH}"
SANITIZED_SOURCE="$(printf '%s' "$SOURCE_BRANCH" | tr '/' '-')"
INTEGRATION_BRANCH="integration/${SANITIZED_SOURCE}-to-${TARGET_BRANCH}"

if ! git diff --quiet || ! git diff --cached --quiet; then
  echo "[prepare-integration] El arbol de trabajo no esta limpio. Haz commit o stash antes de continuar."
  exit 1
fi

echo "[prepare-integration] Actualizando refs remotas..."
git fetch "$REMOTE" "$SOURCE_BRANCH" "$TARGET_BRANCH"

if ! git show-ref --verify --quiet "refs/remotes/${SOURCE_REF}"; then
  echo "[prepare-integration] No existe ${SOURCE_REF}."
  exit 1
fi

if ! git show-ref --verify --quiet "refs/remotes/${TARGET_REF}"; then
  echo "[prepare-integration] No existe ${TARGET_REF}."
  exit 1
fi

MERGE_BASE="$(git merge-base "$SOURCE_REF" "$TARGET_REF")"
COMMITS="$(git rev-list --reverse "${MERGE_BASE}..${SOURCE_REF}")"

if [ -z "$COMMITS" ]; then
  echo "[prepare-integration] No hay commits nuevos en ${SOURCE_REF} respecto a ${TARGET_REF}."
  exit 0
fi

echo "[prepare-integration] Creando rama ${INTEGRATION_BRANCH} desde ${TARGET_REF}..."
git checkout -B "$INTEGRATION_BRANCH" "$TARGET_REF"

echo "[prepare-integration] Aplicando commits con cherry-pick..."
for commit in $COMMITS; do
  echo "  - $(git show -s --format='%h %s' "$commit")"
  if ! git cherry-pick "$commit"; then
    echo
    echo "[prepare-integration] El cherry-pick tuvo conflictos."
    echo "Resuelvelos y continua con:"
    echo "  git cherry-pick --continue"
    echo "Si necesitas cancelar:"
    echo "  git cherry-pick --abort"
    exit 1
  fi
done

echo
echo "[prepare-integration] Rama lista: ${INTEGRATION_BRANCH}"
echo "Siguientes pasos:"
echo "  git push -u ${REMOTE} ${INTEGRATION_BRANCH}"
echo "  abrir MR de ${INTEGRATION_BRANCH} -> ${TARGET_BRANCH}"
