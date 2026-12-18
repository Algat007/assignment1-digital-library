# Assignment 1 – Digital Library System

Topic 11: Digital Library System. A simple Java console project with three classes.

## Classes

- **Book** – title, author, ISBN, year, availability. Has getters/setters with checks and `isOlderThan()` to compare two books by year.
- **LibraryUser** – name, user ID and an array of borrowed books (max 3). Methods `borrowBook()` and `returnBook()`.
- **Library** – name, address and an array of books. Methods `addBook()`, `findByTitle()`, `countAvailable()`, `getOldestBook()`, `printBooks()`.
- **Main** – creates objects, prints them to the console, borrows/returns books and compares books and users.

## How to run

```bash
cd src
javac *.java
java Main
```
