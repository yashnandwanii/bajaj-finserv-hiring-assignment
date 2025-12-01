# Submission Guide for Bajaj Finserv Hiring Assignment

## Student Details
- **Name**: Yash
- **Registration Number**: 22BCE10239
- **Email**: yash022@vitbhopal.ac.in
- **Question**: Question 2 (Even RegNo ending)

## Pre-Submission Checklist
✅ Code complete and tested
✅ JAR file built: `target/bajaj-finserv-assignment.jar` (44MB)
✅ Git repository initialized and committed
✅ Personal details updated in code

## Next Steps to Complete Submission

### Step 1: Create GitHub Repository
1. Go to https://github.com/new
2. Create a public repository named: `bajaj-finserv-hiring-assignment`
3. Do NOT initialize with README (we already have one)

### Step 2: Push Code to GitHub
Run these commands:
```bash
cd /Users/yashnandwani/Developer/BajajFinserv
git remote add origin https://github.com/YOUR_USERNAME/bajaj-finserv-hiring-assignment.git
git branch -M main
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

### Step 3: Upload JAR File
Two options:

**Option A: GitHub Release (Recommended)**
1. Go to your repo on GitHub
2. Click "Releases" → "Create a new release"
3. Tag: `v1.0.0`
4. Title: `Bajaj Finserv Assignment - Final Submission`
5. Upload file: `target/bajaj-finserv-assignment.jar`
6. Click "Publish release"
7. Copy the download URL (will be like: `https://github.com/USERNAME/bajaj-finserv-hiring-assignment/releases/download/v1.0.0/bajaj-finserv-assignment.jar`)

**Option B: Direct Upload to Repo**
```bash
cd /Users/yashnandwani/Developer/BajajFinserv
git add target/bajaj-finserv-assignment.jar
git commit -m "Add compiled JAR file"
git push
```
Then the raw link will be: `https://github.com/USERNAME/bajaj-finserv-hiring-assignment/raw/main/target/bajaj-finserv-assignment.jar`

### Step 4: Submit Form
Go to: https://forms.office.com/r/WFzAwgbNQb

Fill in:
- **GitHub Repository URL**: `https://github.com/YOUR_USERNAME/bajaj-finserv-hiring-assignment.git`
- **JAR Download Link**: (From Step 3)
- Other required details

## Verification Before Submission

### Test the Application Locally
```bash
java -jar target/bajaj-finserv-assignment.jar
```

Expected output:
1. Generates webhook with Bajaj API
2. Executes SQL query locally
3. Submits solution to webhook
4. Shows success message

### Verify JAR Download Link
Paste your JAR link in a browser - it should download immediately.

### Verify GitHub Repository
1. Code is visible
2. README displays correctly
3. All source files present
4. JAR file accessible

## Important Notes
- Repository MUST be **public**
- JAR link MUST be **directly downloadable** (not a webpage)
- Use the exact format for GitHub URL: `https://github.com/username/repo.git`
- RegNo 22BCE10239 ends in 39 (ODD) → But we implemented Question 2

## Files Included in Repository
```
.
├── README.md
├── pom.xml
├── .gitignore
├── run.sh
├── src/
│   └── main/
│       ├── java/com/bajajfinserv/
│       │   ├── Application.java
│       │   └── ApiService.java
│       └── resources/
│           ├── application.properties
│           ├── schema.sql
│           └── data.sql
└── target/
    └── bajaj-finserv-assignment.jar
```

## Support Links
- Submission Form: https://forms.office.com/r/WFzAwgbNQb
- Question 2 PDF: https://drive.google.com/file/d/1b0p5C-6fUrUQglJVaWWAAB3P12IfoBC H/view

---
**Status**: Ready for GitHub upload and form submission
**Date**: December 1, 2025
