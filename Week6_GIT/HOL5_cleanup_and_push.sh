#!/usr/bin/env bash
# GIT HOL 5 - Cleanup and push
set -euo pipefail

# This script assumes you're already inside a repo from prior HOLs.
# For a clean run, cd into the GitConflictDemo directory from HOL 4.

cd "${1:-GitConflictDemo}"

# Verify clean state on main
git checkout main
git status

# List branches
git branch -a

# Pull latest from remote (safe no-op if no remote)
if git remote get-url origin >/dev/null 2>&1; then
    git pull origin main --rebase || true
fi

# Merge and delete stray local branches (e.g., a hotfix branch)
if git show-ref --quiet refs/heads/hotfix; then
    git merge hotfix -m "Merge hotfix"
    git branch -d hotfix
fi

# Push everything if we have a remote
if git remote get-url origin >/dev/null 2>&1; then
    git push origin main
fi

git log --oneline --graph --decorate --all
echo "HOL 5 complete."
