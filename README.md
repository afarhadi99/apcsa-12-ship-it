# AP CSA — Assignment 12: Ship It
**Swing windows, events, and your final study plan. Sessions 70-74.**

Yeshivah of Flatbush · AP Computer Science A · 2026-27

---

## How to work

1. **Fork** this repo to your own account (Fork button, top right).
2. Open your fork in a **Codespace** (green Code button > Codespaces tab > Create codespace on main).
3. Do the exercise in class, then the homework. **Commit with a real message** and push.
4. Submit the URL of **your fork** (it must have your username in it) in Google Classroom.
5. Stop your Codespace when you are done.

## How to see your window

A codespace runs in the cloud, so it needs a desktop to show a Swing window. This repo sets one up for you.

1. Create the codespace on **your fork**. The first start takes a few minutes.
2. Open the **PORTS** tab, find port **6080** (Desktop), and click the globe icon.
3. Click **Connect**. The password is `vscode`.
4. Run your program. The window opens on that desktop, not inside the editor.

**In your project repo:** copy the `.devcontainer` folder from here into your project, commit it, then create a new codespace on your project.

**Running on your own computer?** You do not need any of this. The window just opens.

## Exercises

| Session | File | Type | Name |
|---|---|---|---|
| S70 | `src/PiggyBankWindow.java` | Classwork | PiggyBankWindow |
| S70 | your project repo, `src/MainScreen.java` | Homework | MainScreen (static) |
| S71 | `src/PiggyBankApp.java` | Classwork | PiggyBank comes alive |
| S71 | your project repo, `src/MainScreen.java` | Homework | MainScreen Comes Alive |
| S74 | `exercises/StudyPlan.md` | Classwork | Study plan and final build lab |
| S74 | `exercises/Corrections.md` | Homework | Corrections and RemoveNegatives |

## Traps to watch for

- **setVisible(true) is the last line.**
- **Listeners call your object, then refresh.** No logic inside the listener.
- **Use a layout manager,** never pixel positions.

Slides for every session are in the [apcsa-slides](https://github.com/afarhadi99/apcsa-slides) repo.
