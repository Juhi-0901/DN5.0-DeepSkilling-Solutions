# Week 6 - GIT Hands-On (5 exercises)

Each hands-on is captured as a runnable shell script + a walkthrough README. Run them in a scratch
directory (not this one!) since they create/delete files.

| Hands-On | Topic | Script |
|----------|-------|--------|
| 1 | Setup, init, add, commit, push | `HOL1_setup_init_add_commit_push.sh` |
| 2 | .gitignore for unwanted files | `HOL2_gitignore.sh` |
| 3 | Branching & merging | `HOL3_branching_merging.sh` |
| 4 | Conflict resolution | `HOL4_conflict_resolution.sh` |
| 5 | Cleanup & push to remote | `HOL5_cleanup_and_push.sh` |

## Prerequisites

- Git installed (`git --version`)
- A GitHub / GitLab account (do NOT use company credentials as the source docs remind you)
- A remote empty repo to push to (replace `<remote-url>` placeholders in the scripts)

## Run

```bash
mkdir /tmp/git-lab && cd /tmp/git-lab
bash /path/to/HOL1_setup_init_add_commit_push.sh
```
