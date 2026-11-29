```
<!--
╔══════════════════════════════════════════════════════════════╗
║                  GITHUB PROFILE README                     ║
║                                                              ║
║  Replace all placeholders with your actual information.       ║
║  Repository name must match your GitHub username.             ║
╚══════════════════════════════════════════════════════════════╝
-->

<!-- ==================== BANNER ==================== -->

<picture>
  <source
    media="(prefers-color-scheme: dark)"
    srcset="https://capsule-render.vercel.app/api?type=waving&color=0:EF93C4,100:FF69B4&height=220&section=header&text=[YOUR_NAME]&fontSize=55&fontColor=ffffff&fontAlignY=38&desc=[YOUR_TITLE]&descAlignY=60&descSize=18"
  />
  <source
    media="(prefers-color-scheme: light)"
    srcset="https://capsule-render.vercel.app/api?type=waving&color=0:F8BBD0,100:EF93C4&height=220&section=header&text=[YOUR_NAME]&fontSize=55&fontColor=ffffff&fontAlignY=38&desc=[YOUR_TITLE]&descAlignY=60&descSize=18"
  />
  <img
    src="https://capsule-render.vercel.app/api?type=waving&color=0:EF93C4,100:FF69B4&height=220&section=header&text=[YOUR_NAME]&fontSize=55&fontColor=ffffff&fontAlignY=38&desc=[YOUR_TITLE]&descAlignY=60&descSize=18"
    width="100%"
    alt="Profile banner"
  />
</picture>

<!-- ==================== INTRODUCTION ==================== -->

<div align="center">

# Hey there, I'm [YOUR_NAME] 👋

<img
  src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=500&size=22&duration=3000&pause=1000&color=EF93C4&center=true&vCenter=true&width=600&lines=[YOUR_ROLE];[YOUR_INTEREST_1];[YOUR_INTEREST_2];Welcome+to+my+GitHub+profile!"
  alt="Typing SVG"
/>

<br/>

[![GitHub followers](https://img.shields.io/github/followers/[YOUR_USERNAME]?style=for-the-badge&logo=github&label=Followers&color=EF93C4&labelColor=1a1b27)](https://github.com/[YOUR_USERNAME]?tab=followers)
[![GitHub stars](https://img.shields.io/github/stars/[YOUR_USERNAME]?style=for-the-badge&logo=github&label=Stars&color=F8BBD0&labelColor=1a1b27)](https://github.com/[YOUR_USERNAME]?tab=repositories)
![Profile Views](https://komarev.com/ghpvc/?username=[YOUR_USERNAME]&style=for-the-badge&color=FF69B4&label=PROFILE+VIEWS)

</div>

---

<!-- ==================== ABOUT ME ==================== -->

<h2 align="center">🌸 About Me</h2>

<table>
<tr>
<td width="65%" valign="middle">

### Hello, World! 👋

I'm **[YOUR_NAME]**, a [YOUR_ROLE] passionate about building meaningful digital experiences.

- 🎓 Currently studying [YOUR_EDUCATION]
- 💻 Interested in [YOUR_INTERESTS]
- 🌱 Currently learning [CURRENTLY_LEARNING]
- 🚀 Working on [CURRENT_PROJECT]
- 🎯 Goal: [YOUR_GOAL]
- 💬 Ask me about [YOUR_EXPERTISE]
- 📍 Based in [YOUR_LOCATION]

I enjoy exploring new technologies, solving problems, and turning ideas into practical projects.

</td>

<td width="35%" align="center" valign="middle">

<img
  src="[YOUR_IMAGE_URL]"
  width="220"
  alt="Profile illustration"
/>

</td>
</tr>
</table>

---

<!-- ==================== TECH STACK ==================== -->

<h2 align="center">🛠️ Tech Stack & Tools</h2>

<div align="center">

### Languages

<img src="https://skillicons.dev/icons?i=java,python,c,cpp,js,ts&theme=light" alt="Programming languages" />

### Frontend Development

<img src="https://skillicons.dev/icons?i=html,css,react,tailwind&theme=light" alt="Frontend technologies" />

### Backend & Database

<img src="https://skillicons.dev/icons?i=nodejs,express,mongodb,mysql,firebase&theme=light" alt="Backend technologies" />

### Tools & Platforms

<img src="https://skillicons.dev/icons?i=git,github,vscode,figma,linux&theme=light" alt="Development tools" />

</div>

---

<!-- ==================== GITHUB STATS ==================== -->

<h2 align="center">📊 GitHub Statistics</h2>

<div align="center">

<img
  width="49%"
  src="https://github-readme-stats.vercel.app/api?username=[YOUR_USERNAME]&show_icons=true&hide_border=true&bg_color=0D1117&title_color=EF93C4&icon_color=FF69B4&text_color=F8BBD0&rank_icon=github"
  alt="GitHub statistics"
/>

<img
  width="49%"
  src="https://github-readme-stats.vercel.app/api/top-langs/?username=[YOUR_USERNAME]&layout=compact&hide_border=true&bg_color=0D1117&title_color=EF93C4&text_color=F8BBD0"
  alt="Top languages"
/>

<br/><br/>

<img
  width="70%"
  src="https://streak-stats.demolab.com?user=[YOUR_USERNAME]&theme=transparent&hide_border=true&ring=EF93C4&fire=FF69B4&currStreakLabel=F8BBD0&sideLabels=EF93C4&currStreakNum=FF69B4&sideNums=F8BBD0&dates=AAAAAA"
  alt="GitHub contribution streak"
/>

</div>

---

<!-- ==================== ACTIVITY GRAPH ==================== -->

<h2 align="center">📈 Contribution Activity</h2>

<div align="center">

<img
  src="https://github-readme-activity-graph.vercel.app/graph?username=[YOUR_USERNAME]&bg_color=0D1117&color=F8BBD0&line=EF93C4&point=FF69B4&area=true&area_color=EF93C4&hide_border=true"
  width="100%"
  alt="GitHub activity graph"
/>

</div>

---

<!-- ==================== CONTRIBUTION SNAKE ==================== -->

<h2 align="center">🐍 Contribution Snake</h2>

<div align="center">

<img
  src="https://raw.githubusercontent.com/[YOUR_USERNAME]/[YOUR_USERNAME]/output/github-contribution-grid-snake.svg"
  alt="Contribution snake animation"
/>

</div>

<!--
IMPORTANT: The snake animation requires a GitHub Action.

Create this file in your profile repository:

.github/workflows/snake.yml

Add the following workflow:

name: Generate Contribution Snake

on:
  schedule:
    - cron: "0 0 * * *"
  workflow_dispatch:

permissions:
  contents: write

jobs:
  generate:
    runs-on: ubuntu-latest

    steps:
      - name: Generate Snake
        uses: Platane/snk@v3
        with:
          github_user_name: ${{ github.repository_owner }}
          outputs: |
            dist/github-contribution-grid-snake.svg
            dist/github-contribution-grid-snake-dark.svg?palette=github-dark

      - name: Deploy Snake
        uses: crazy-max/ghaction-github-pages@v4
        with:
          target_branch: output
          build_dir: dist
        env:
          GITHUB_TOKEN: ${{ secrets.GITHUB_TOKEN }}

After creating the workflow:
1. Go to your repository Settings.
2. Open Actions → General.
3. Allow GitHub Actions to create and approve pull requests if needed.
4. Go to the Actions tab.
5. Run the Generate Contribution Snake workflow manually.
6. Check that the output branch is created.

The snake image will be generated from your contribution graph.
-->

---

<!-- ==================== FEATURED PROJECTS ==================== -->

<h2 align="center">🚀 Featured Projects</h2>

<div align="center">

<table>
<tr>
<td width="50%" align="center">

### [PROJECT_1_NAME]

[![Repository](https://img.shields.io/badge/GitHub-Repository-FF69B4?style=for-the-badge&logo=github&logoColor=white)](https://github.com/[YOUR_USERNAME]/[PROJECT_1_REPO])

[PROJECT_1_DESCRIPTION]

**Tech:** [PROJECT_1_TECH_STACK]

</td>

<td width="50%" align="center">

### [PROJECT_2_NAME]

[![Repository](https://img.shields.io/badge/GitHub-Repository-FF69B4?style=for-the-badge&logo=github&logoColor=white)](https://github.com/[YOUR_USERNAME]/[PROJECT_2_REPO])

[PROJECT_2_DESCRIPTION]

**Tech:** [PROJECT_2_TECH_STACK]

</td>
</tr>

<tr>
<td width="50%" align="center">

### [PROJECT_3_NAME]

[![Repository](https://img.shields.io/badge/GitHub-Repository-FF69B4?style=for-the-badge&logo=github&logoColor=white)](https://github.com/[YOUR_USERNAME]/[PROJECT_3_REPO])

[PROJECT_3_DESCRIPTION]

**Tech:** [PROJECT_3_TECH_STACK]

</td>

<td width="50%" align="center">

### [PROJECT_4_NAME]

[![Repository](https://img.shields.io/badge/GitHub-Repository-FF69B4?style=for-the-badge&logo=github&logoColor=white)](https://github.com/[YOUR_USERNAME]/[PROJECT_4_REPO])

[PROJECT_4_DESCRIPTION]

**Tech:** [PROJECT_4_TECH_STACK]

</td>
</tr>
</table>

</div>

---

<!-- ==================== CONNECT ==================== -->

<h2 align="center">🤝 Let's Connect</h2>

<div align="center">

<a href="https://www.linkedin.com/in/[YOUR_LINKEDIN_USERNAME]">
  <img src="https://img.shields.io/badge/LinkedIn-Connect-FF69B4?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn"/>
</a>

<a href="https://x.com/[YOUR_X_USERNAME]">
  <img src="https://img.shields.io/badge/X-Follow-F8BBD0?style=for-the-badge&logo=x&logoColor=black" alt="X"/>
</a>

<a href="https://www.instagram.com/[YOUR_INSTAGRAM_USERNAME]">
  <img src="https://img.shields.io/badge/Instagram-Follow-FF69B4?style=for-the-badge&logo=instagram&logoColor=white" alt="Instagram"/>
</a>

<a href="https://www.tiktok.com/@[YOUR_TIKTOK_USERNAME]">
  <img src="https://img.shields.io/badge/TikTok-Follow-F8BBD0?style=for-the-badge&logo=tiktok&logoColor=black" alt="TikTok"/>
</a>

<a href="https://www.youtube.com/@[YOUR_YOUTUBE_USERNAME]">
  <img src="https://img.shields.io/badge/YouTube-Subscribe-FF69B4?style=for-the-badge&logo=youtube&logoColor=white" alt="YouTube"/>
</a>

<a href="mailto:[YOUR_EMAIL]">
  <img src="https://img.shields.io/badge/Email-Contact-F8BBD0?style=for-the-badge&logo=gmail&logoColor=black" alt="Email"/>
</a>

</div>

---

<!-- ==================== FOOTER ==================== -->

<div align="center">

### ✨ Thanks for visiting my profile! ✨

**[YOUR_FOOTER_MESSAGE]**

<img
  src="https://capsule-render.vercel.app/api?type=waving&color=0:FF69B4,100:EF93C4&height=120&section=footer"
  width="100%"
  alt="Pink waving footer"
/>

</div>
```
