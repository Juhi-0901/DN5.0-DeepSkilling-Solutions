#!/usr/bin/env bash
# GIT HOL 2 - .gitignore for unwanted files
set -euo pipefail

mkdir -p GitIgnoreDemo && cd GitIgnoreDemo
git init -b main
git config user.name "Raktim"
git config user.email "raktim@example.com"

# Create some tracked and unwanted files
echo "important content" > app.py
mkdir -p logs && echo "debug=1" > logs/app.log
touch build.tmp secret.env

# Create a .gitignore
cat > .gitignore << 'INNER'
# ignore log directory and its contents
logs/
# ignore all .tmp files anywhere
*.tmp
# ignore secrets
*.env
# ignore node_modules, target, dist etc.
node_modules/
target/
dist/
INNER

git add .
git status                    # only .gitignore and app.py should appear
git commit -m "Add app.py and .gitignore"

# Prove ignored files stay ignored
touch new.tmp                 # ignored
echo "leaked" > .env          # ignored
git status                    # working tree clean

echo "HOL 2 complete."
