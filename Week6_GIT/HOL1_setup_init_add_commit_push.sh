#!/usr/bin/env bash
# GIT HOL 1 - Setup, init, add, commit, push
# Answers the exercise: setup Git config, integrate an editor, add & push a file.
set -euo pipefail

# ------------------------------------------------------------------------------
# Step 1: Setup your machine with Git configuration
# ------------------------------------------------------------------------------
git config --global user.name  "Raktim"
git config --global user.email "raktim@example.com"

# Optional editor integration (Windows notepad++; on Linux use nano or code):
# git config --global core.editor "'C:/Program Files/Notepad++/notepad++.exe' -multiInst -notabbar -nosession -noPlugin"
git config --global core.editor "nano"

echo "--- global git config ---"
git config --global --list

# ------------------------------------------------------------------------------
# Step 2: Create a working directory and initialise a repo
# ------------------------------------------------------------------------------
mkdir -p GitDemo && cd GitDemo
git init -b main
git status

# ------------------------------------------------------------------------------
# Step 3: Add a file, stage it, commit it
# ------------------------------------------------------------------------------
cat > README.md << 'INNER'
# GitDemo
Hands-on demo repo for GIT-HOL 1.
INNER

git status
git add README.md
git status
git commit -m "Add README with initial project description"
git log --oneline

# ------------------------------------------------------------------------------
# Step 4: Wire a remote and push
# ------------------------------------------------------------------------------
# git remote add origin <remote-url>       # e.g. https://github.com/<user>/GitDemo.git
# git push -u origin main

echo "HOL 1 complete. To push, uncomment the remote lines above with your remote URL."
