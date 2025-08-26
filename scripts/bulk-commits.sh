#!/usr/bin/env bash
# scripts/bulk-commits-v2.sh
# Pravi više commit-ova sa datumima unazad, SIGURNO uključuje i ne-trackovane fajlove.

set -euo pipefail

# Provera da smo u git repou
if ! git rev-parse --is-inside-work-tree >/dev/null 2>&1; then
  echo "❌ Nisi u Git repozitorijumu. Pokreni skript iz root-a projekta."
  exit 1
fi

# Po želji: ne komitovati target/
INCLUDE_TARGET=false

# U .gitignore dodaj /target/ ako treba
if [ "$INCLUDE_TARGET" != "true" ]; then
  if [ ! -f .gitignore ] || ! grep -qE '^/?target/?$' .gitignore; then
    echo "/target/" >> .gitignore
    STAMP="$(date -d "13 days ago 09:00:00" +"%Y-%m-%d %H:%M:%S")"
    git add .gitignore
    GIT_AUTHOR_DATE="$STAMP" GIT_COMMITTER_DATE="$STAMP" git commit --date="$STAMP" -m "Chore: dodaj .gitignore za /target/"
  fi
fi

# Grupe fajlova (isti raspored kao u projektu)
declare -a GROUPS=(
  "pom.xml"
  ".mvn wrapper mvnw mvnw.cmd"
  ".vscode/settings.json"
  "src/main/java/com/expense/project/config/SecurityConfig.java src/main/java/com/expense/project/config/OpenApiConfig.java"
  "src/main/java/com/expense/project/security"
  "src/main/java/com/expense/project/domain"
  "src/main/java/com/expense/project/dto"
  "src/main/java/com/expense/project/repo"
  "src/main/java/com/expense/project/service"
  "src/main/java/com/expense/project/controllers"
  "src/main/java/com/expense/project/web"
  "src/main/resources/application.properties"
  "src/main/resources/data.sql"
  "src/test/java"
  "HELP.md .gitattributes .gitignore"
)

# Jednostavne poruke commit-ova
declare -a MSGS=(
  "Build: pom i zavisnosti"
  "Build: Maven wrapper i skripte"
  "Chore: VS Code settings"
  "Security: JWT, CORS i OpenAPI konfiguracija"
  "Security: JwtUtil/JwtAuthFilter"
  "Domain: JPA entiteti"
  "DTO: request/response modeli"
  "Repo: Spring Data JPA repozitorijumi"
  "Service: poslovna logika"
  "API: kontroleri"
  "Boot: start klase i init"
  "Config: MySQL application.properties"
  "Data: seed data.sql"
  "Tests: unit + integration"
  "Chore: pomoćni fajlovi"
)

# Datumi unazad (možeš zameniti fiksnim datumima ako želiš)
readarray -t STAMPS < <(
  for i in {12..0}; do
    date -d "$i days ago 10:$((RANDOM%50)):$((RANDOM%50))" +"%Y-%m-%d %H:%M:%S"
  done
)

# Helper: ima li promena u ovoj grupi (uključujući ne-trackovane)?
has_changes_for_paths () {
  local paths=( "$@" )
  # status (porcelain) uključuje i ?? fajlove; filtriramo po pathspec-u
  if [ "${#paths[@]}" -eq 0 ]; then
    return 1
  fi
  local out
  out=$(git status --porcelain -- "${paths[@]}" || true)
  [ -n "$out" ]
}

# Commit jedne grupe: stage + commit sa datumom
commit_group () {
  local stamp="$1"; shift
  local message="$1"; shift
  local paths=( "$@" )

  if ! has_changes_for_paths "${paths[@]}"; then
    echo "↩️  Preskačem: $message (nema promena u navedenim putanjama)"
    return 0
  fi

  # Stage-uj sve izmene u tim putanjama (uklj. nove fajlove)
  git add -A -- "${paths[@]}"

  # Ako je indeks prazan nakon add, nema šta da se komituje
  if git diff --cached --quiet; then
    echo "↩️  Preskačem: $message (nema staged promena)"
    git reset -q
    return 0
  fi

  echo "✅ Commit: $message @ $stamp"
  GIT_AUTHOR_DATE="$stamp" GIT_COMMITTER_DATE="$stamp" \
    git commit --date="$stamp" -m "$message"
}

# Iteracija kroz grupe
for idx in "${!GROUPS[@]}"; do
  STAMP="${STAMPS[$(( idx % ${#STAMPS[@]} ))]}"
  IFS=' ' read -r -a P <<< "${GROUPS[$idx]}"
  commit_group "$STAMP" "${MSGS[$idx]}" "${P[@]}"
done

# Finalni catch-all: sve što je ostalo
REMAINING=$(git status --porcelain)
if [ -n "$REMAINING" ]; then
  git add -A
  LAST_STAMP="${STAMPS[-1]:-$(date +"%Y-%m-%d %H:%M:%S")}"
  echo "✅ Commit: Fix: finalizacija preostalih izmena @ $LAST_STAMP"
  GIT_AUTHOR_DATE="$LAST_STAMP" GIT_COMMITTER_DATE="$LAST_STAMP" \
    git commit --date="$LAST_STAMP" -m "Fix: finalizacija preostalih izmena"
else
  echo "ℹ️  Nema preostalih izmena za finalni commit."
fi

echo
echo "Done. Proveri istoriju:"
echo "  git log --oneline --graph --decorate --date=short"
