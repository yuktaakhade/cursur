# Push MovieWorld to GitHub

Your repo is initialized with a clean initial commit on `main`. Follow one of the options below to create the GitHub repo and push.

## Option A: GitHub CLI (recommended)

1. **Log in to GitHub**
   ```powershell
   gh auth login
   ```
   Follow the prompts (browser or token).

2. **Create the repo and push**
   ```powershell
   cd "c:\Users\yuktaa\Desktop\cursur"
   gh repo create movie-world --public --source . --remote origin --push
   ```
   This creates `https://github.com/YOUR_USERNAME/movie-world`, sets `origin`, and pushes `main`.

   To use a different repo name, replace `movie-world` with your choice.

## Option B: Create repo on GitHub, then push

1. **Create a new repository on GitHub**
   - Go to [github.com/new](https://github.com/new)
   - Repository name: `movie-world` (or your choice)
   - Visibility: Public
   - **Do not** add a README, .gitignore, or license (you already have them)

2. **Add remote and push**
   ```powershell
   cd "c:\Users\yuktaa\Desktop\cursur"
   git remote add origin https://github.com/YOUR_USERNAME/movie-world.git
   git push -u origin main
   ```
   Replace `YOUR_USERNAME` with your GitHub username.

   If you use SSH:
   ```powershell
   git remote add origin git@github.com:YOUR_USERNAME/movie-world.git
   git push -u origin main
   ```

## What’s already done

- Git initialized, branch `main`
- `.gitignore` in place (no `.venv`, `target/`, `.env`, `.vscode`, `.tools`, etc.)
- Initial commit with source only (no secrets; credentials via env vars)
- Root `README.md` and `movie-world-api/` docs included

After pushing, your code will be on GitHub on the `main` branch.
