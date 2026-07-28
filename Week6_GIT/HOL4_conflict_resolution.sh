#!/usr/bin/env bash
# GIT HOL 4 - Conflict resolution
set -euo pipefail

mkdir -p GitConflictDemo && cd GitConflictDemo
git init -b main
git config user.name "Raktim"
git config user.email "raktim@example.com"

# Baseline
cat > hello.xml << 'INNER'
<greeting>
    <message>hello</message>
</greeting>
INNER
git add hello.xml && git commit -m "Initial hello.xml on main"

# Verify master (main) is clean
git status

# Create GitWork branch, edit hello.xml there, commit
git checkout -b GitWork
sed -i 's/hello/hello from GitWork/' hello.xml
git status
git commit -am "Change greeting on GitWork branch"

# Meanwhile, change on main
git checkout main
sed -i 's/hello/hello from main/' hello.xml
git commit -am "Change greeting on main"

# Attempt to merge - conflict expected
if git merge GitWork -m "Merge GitWork into main"; then
    echo "no conflict (unexpected)"
else
    echo "conflict detected - resolving..."
    # Show conflict markers
    cat hello.xml
    # Resolve by keeping BOTH messages
    cat > hello.xml << 'INNER'
<greeting>
    <message>hello from main and GitWork</message>
</greeting>
INNER
    git add hello.xml
    git commit -m "Resolve merge conflict by combining both messages"
fi

git log --graph --oneline --all
echo "HOL 4 complete."
