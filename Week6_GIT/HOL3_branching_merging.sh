#!/usr/bin/env bash
# GIT HOL 3 - Branching and merging
set -euo pipefail

mkdir -p GitBranchDemo && cd GitBranchDemo
git init -b main
git config user.name "Raktim"
git config user.email "raktim@example.com"

echo "line 1 on main" > file.txt
git add file.txt && git commit -m "Initial commit on main"

# Create and switch to a new branch
git checkout -b GitNewBranch
echo "line 2 on GitNewBranch" >> file.txt
git commit -am "Add line 2 on GitNewBranch"

# See it exists
git branch                    # * GitNewBranch, main

# Switch back and merge
git checkout main
git merge GitNewBranch -m "Merge GitNewBranch into main"
cat file.txt                  # both lines present

# View history
git log --graph --oneline --all

# Delete merged branch
git branch -d GitNewBranch

echo "HOL 3 complete."
