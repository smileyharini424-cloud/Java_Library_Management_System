# Java Library Management System

## Explanation
A console-based Library Management System developed using Java. It manages books and members, supports borrowing and returning books, tracks due dates, and stores information permanently using CSV files.

## Problem Statement
Managing library books and member borrowing records manually can be difficult. This project provides a simple system to organize books, register members, manage book transactions, and identify overdue books.

## Features
- Add new books.
- Register library members.
- Search books by title or author.
- Issue books to members.
- Return borrowed books.
- Display books sorted by title.
- Display borrowed books sorted by due date.
- Identify overdue books.
- Save and load records using CSV files.
- Handle commas in book titles and author names.

## How It Works
1. The user selects an option from the menu.
2. The system performs the requested library operation.
3. Book and member information is managed using Java Collections.
4. Borrowed books receive a 14-day return period.
5. The system saves information in `books.csv` and `members.csv`.
6. Saved information is loaded when the application starts again.

## Technologies Used
- Java
- Java Collections Framework
- File Handling
- CSV
- LocalDate
- VS Code

## Data Structure Used
- HashMap – Stores books using ISBN as the key.
- ArrayList – Stores members and borrowed book records.
- Comparator – Sorts books and borrowing records.

## Methods Used
- `addBook()`
- `addMember()`
- `searchBook()`
- `issueBook()`
- `returnBook()`
- `listBooks()`
- `listBorrowedBooksSortedByDueDate()`
- `listOverdueBooks()`
- `saveData()`
- `loadData()`

## Program Flow
1. Start the application.
2. Load existing book and member records.
3. Display the library menu.
4. Accept the user's choice.
5. Perform the selected operation.
6. Save updated records.
7. Exit the application.

## Sample Input
```text
ISBN: 101
Title: Harry Potter
Author: J.K. Rowling
```

## Sample Output
```text
Book added successfully!

Books Sorted by Title:
ISBN: 101, Title: Harry Potter,
Author: J.K. Rowling, Available: true
```

## Time Complexity
- Add book: O(1) average
- Search book: O(n)
- Find member: O(m)
- Sort books: O(n log n)
- Sort borrowed books: O(b log b)

Here, n represents the number of books, m the number of members, and b the number of borrowed books.

## Space Complexity
O(n + m + b), for storing books, members, and borrowing records.

## Key Learning
- Understanding Java Collections.
- Using HashMap and ArrayList.
- Implementing object-oriented programming.
- Working with file handling.
- Reading and writing CSV files.
- Using LocalDate for date management.
- Sorting data using Comparator.
- Building a menu-driven Java application.

## File Location
`Java_Library_Management_System/`

## Repository Structure
```text
Java_Library_Management_System/
│
├── Book.java
├── Member.java
├── Library.java
├── Main.java
├── books.csv
├── members.csv
└── README.md
```

## Author
V.Harini