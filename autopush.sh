#!/bin/bash

# ==========================================
# APKHAI - AUTO GIT PUSH SCRIPT (ANDROID)
# ==========================================

REPO_URL="https://github.com/dipakrajput55447-glitch/Apkhai.git"
BRANCH="main"

GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m'

echo -e "${GREEN}[*] Starting Auto-Push for Apkhai...${NC}"

# 1. Check git
if ! command -v git &> /dev/null; then
    echo -e "${RED}[!] Git is not installed. Installing...${NC}"
    pkg install git -y
fi

# 2. Init repo if needed
if [ ! -d ".git" ]; then
    echo -e "${YELLOW}[*] Initializing git repo...${NC}"
    git init
    git branch -M $BRANCH
    git remote add origin $REPO_URL
else
    if ! git remote | grep -q origin; then
        git remote add origin $REPO_URL
    else
        git remote set-url origin $REPO_URL
    fi
fi

# 3. Git config (agar pehle se nahi hai)
if [ -z "$(git config user.name)" ]; then
    git config --global user.name "dipakrajput55447-glitch"
    git config --global user.email "dipakrajput55447@gmail.com"
    git config --global credential.helper store
fi

# 4. Stage
echo -e "${GREEN}[*] Staging files...${NC}"
git add .

# 5. Check changes
if git diff-index --quiet HEAD --; then
    echo -e "${RED}[-] No changes detected. Everything is up to date.${NC}"
    exit 0
fi

# 6. Commit
COMMIT_MSG="Auto-deploy Apkhai: $(date '+%Y-%m-%d %H:%M:%S')"
echo -e "${GREEN}[*] Committing: $COMMIT_MSG${NC}"
git commit -m "$COMMIT_MSG"

# 7. Push
echo -e "${GREEN}[*] Pushing to GitHub...${NC}"
git push -u origin $BRANCH

if [ $? -eq 0 ]; then
    echo -e "${GREEN}[+] SUCCESS! Apkhai code pushed.${NC}"
else
    echo -e "${RED}[-] PUSH FAILED.${NC}"
    echo -e "${YELLOW}[!] Use GitHub PAT (Personal Access Token) as password.${NC}"
fi
