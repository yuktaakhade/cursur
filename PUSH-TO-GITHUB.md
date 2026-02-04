# Push Movie World to GitHub

Your repository is ready to push. Follow these steps.

## 1. Authenticate with GitHub

**Option A – GitHub CLI (recommended)**

```powershell
gh auth login
```

Follow the prompts: choose GitHub.com, HTTPS, and authenticate via browser or token.

**Option B – SSH**

If you use SSH keys, ensure your key is added to GitHub (Settings → SSH and GPG keys).

---

## 2. Create the GitHub Repository

**Option A – GitHub CLI**

```powershell
cd c:\Users\yuktaa\Desktop\cursur
gh repo create movie-world --source=. --public --push
```

This creates a public repo `movie-world` (or `your-username/movie-world`), sets it as the remote, and pushes.

To use a different name:

```powershell
gh repo create YOUR_REPO_NAME --source=. --public --push
```

**Option B – Manual on GitHub.com**

1. Go to [github.com/new](https://github.com/new)
2. Repository name: `movie-world` (or your choice)
3. Visibility: Public
4. Do **not** initialize with README, .gitignore, or license (they already exist locally)
5. Click **Create repository**
6. In your project folder, run:

```powershell
git remote add origin https://github.com/YOUR_USERNAME/movie-world.git
git branch -M main
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

---

## 3. Verify

- Confirm the push on your repo page
- Check that `.venv`, `.tools`, `target/`, `.vscode`, and `.env` are not present (they are in `.gitignore`)

---

## Summary of What’s Committed

- `.gitignore` – ignores build artifacts, virtual envs, IDE files, secrets
- `README.md` – project overview
- `movie-world-api/` – Spring Boot source (no secrets; credentials use env vars)
