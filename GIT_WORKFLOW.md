# Git Workflow

Standard workflow for versioning this project.

Repository: <https://github.com/sudharsan-m-s/internnova-java-development>

## 1. Initialise (first time only)

```powershell
git init
```

## 2. Check status

```powershell
git status
```

## 3. Stage changes

```powershell
git add .
```

## 4. Commit

```powershell
git commit -m "Describe the change"
```

## 5. Branch

```powershell
git branch            # list branches
git branch -M main    # name the default branch main
git checkout -b feature/short-description
```

## 6. Add a remote

```powershell
git remote add origin https://github.com/sudharsan-m-s/internnova-java-development.git
git remote -v
```

## 7. Push

```powershell
git push -u origin main
```

## 8. Verify

```powershell
git status
git log --oneline
git remote -v
```

Then open the repository page on GitHub and confirm the files and commit appear.

## Git Screenshots

The terminal output below shows `git status`, `git add`, `git commit -m "final java application"` (12 files, 602 insertions) and `git push origin main` completing object upload. The `LF will be replaced by CRLF` messages are standard Windows line-ending warnings, not errors.

![Git add, commit and push](../screenshots/15-git-commit-push.png)

> **Placeholder:** the output is cut off after the delta-resolution line. Add a screenshot of the full push result and of the GitHub repository page here, e.g. `screenshots/16-git-push-result.png` and `screenshots/17-github-repository.png`.

Verification on GitHub has not yet been documented.
