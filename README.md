# Yuva Intern Week 4 — Code Refactoring and Optimization

Refactored Java 17 in-memory Inventory Management System.

## Changes
- Product is now immutable, so invalid partial mutations cannot occur.
- Replaced LinkedHashMap with HashMap because insertion order is not required by this application. Average lookup/insert/delete complexity remains O(1).
- Used `putIfAbsent` for concise duplicate-ID detection.
- Used a read-only snapshot for listing products so callers cannot mutate internal state.
- Kept validation and CRUD responsibilities clearly separated.

## Run
Requirements: JDK 17+ and Maven 3.8+.

```bash
mvn test
```
Run `com.yuva.inventory.Main` from an IDE, or compile with `mvn package`.

## GitHub upload
Create a public repository named `yuva-week4-inventory-refactoring`, then run in this folder:

```bash
git init
git add .
git commit -m "Complete Yuva Intern Week 4 refactoring"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/yuva-week4-inventory-refactoring.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username.

## Note
The project is a standalone Week 4 implementation based on the Week 3 inventory project structure. Run `mvn test` locally and use the actual Maven test summary as evidence. No benchmark figures are claimed because no before/after benchmark was run.
