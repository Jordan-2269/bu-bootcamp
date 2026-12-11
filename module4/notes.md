# Module 4 Notes: Git and GitHub

- A repository tracks the full history of a project. `git status` shows what has changed and what is staged.
- The basic cycle is edit, `git add` to stage, then `git commit -m "message"` to save a snapshot. Clear commit messages make the history easy to follow.
- `git push` sends local commits to GitHub, and `git pull` brings down changes made there.
- Branches (`git checkout -b name`) let me work on a change without touching `main`.
- A pull request is how a branch gets reviewed and merged back into `main` on GitHub. After merging, I switch back to `main` and pull to stay in sync.