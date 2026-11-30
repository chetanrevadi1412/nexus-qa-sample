# Checks and flows from Nexus QA

Every file here is one API check (`checks/`) or one flow of API calls (`flows/`) of this application,
written by Nexus QA.

- **Change them in a pull request.** Nexus QA reads the branch back and proposes each change; nothing is
  applied until a person approves it in Nexus QA.
- **Keep the `id`.** It is how Nexus QA knows which check or flow a file is.
- **No credentials.** A sign-in is named (`signIn.mode`), and its secret stays in Nexus QA. A header value
  shown as `<kept in Nexus QA>` keeps the value Nexus QA holds.
