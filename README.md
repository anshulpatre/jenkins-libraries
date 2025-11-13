Jenkins Shared Library
======================

Structure:
- `vars/` for global vars/steps (each file becomes a step)
- `src/` for namespaced Groovy classes
- `resources/` for non-code resources (optional)

How to use:
1) Push this folder to a Git repo (e.g., GitHub).
2) In Jenkins: Manage Jenkins → System → Global Pipeline Libraries
   - Name: `jenkins-shared-library`
   - Default version: main (or a tag)
   - Retrieval method: Modern SCM → Git → your repo URL
3) In any Jenkinsfile:
   ```
   @Library('jenkins-shared-library') _
   ciPipeline(appName: 'demo')
   ```

Local development tip:
- You can add more reusable steps in `vars/` (one per file).
- Keep business logic in `src/org/example/...` and call from vars.



