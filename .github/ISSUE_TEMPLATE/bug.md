---
name: Bug
about: Create bug that needs to be fixed
title: "[BUG]"
labels: bug, feature
assignees: ''

---

### 📊 Bug Metadata
- **Size:** [Large / Medium / Small]
- **Priority:** [Must / Should / Could]
- **Owner:** @username

### 📝 Description
**Describe the bug**
A clear and concise description of what the bug is (e.g., "Calculation for Scania range is off by 10km").

### 🕹️ Reproduction Steps
**To Reproduce**
Steps to reproduce the behavior:
1. Run `Main.java`
2. Enter command 'Search Route'
3. Input 'Sydney' to 'Perth'
4. See error: `NegativeDistanceException`

### 🎯 Expected vs. Actual
**Expected behavior**
The system should return the Scania truck with ID 1005.

**Actual behavior**
The system crashes or returns "No truck found."

### 💻 Technical Context
- **Input used:** (e.g., Package Weight: 45kg)
- **Stack Trace / Error Message:** (Paste your console error here)

### 📋 Fix Checklist
- [ ] Identify failing logic in `RouteService.java`
- [ ] Write a regression test to catch this in the future
- [ ] Verify fix with the "Sydney-Perth" use case
