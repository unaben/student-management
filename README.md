# Student Management

A small console app for managing student records, written in Java.

I come from a React and TypeScript background and wanted to get properly hands-on with Java after working through a full course. Watching tutorials only gets you so far, so I built this to put classes, interfaces, collections, exceptions and streams together in one project.

## What it does

When you run it you get a menu:

```
1. Add student
2. List all students
3. Remove a student
4. Show the top scorer
5. Show the average mark
6. Show students above a given mark
7. List students sorted by mark, highest first
0. Exit
```

Each student has a roll number, a name and a mark out of 100.

## Handling bad input

I wanted it to survive being used badly, so it deals with:

- Letters typed where a number is expected
- Adding a roll number that already exists
- Marks outside 0 to 100
- Names with numbers or symbols in them
- Removing a student who isn't there

Each of these shows a message and returns to the menu instead of crashing.

## Project structure

```
src/
├── Main.java                              # menu loop and user input
├── model/
│   └── Student.java                       # the student, with validation
├── repository/
│   ├── StudentRepository.java             # interface
│   └── InMemoryStudentRepository.java     # HashMap-backed implementation
└── exception/
    └── StudentNotFoundException.java      # custom exception
```

`Main` only talks to the `StudentRepository` interface. The only place it names the in-memory version is where the repository is created, so swapping in a different storage method later wouldn't touch the rest of the menu code.

## What I practised

- **Interfaces:** separating what the repository does from how it stores things
- **Collections:** a `HashMap` keyed by roll number for quick lookups
- **Custom exceptions:** `StudentNotFoundException`, plus catching several exception types in order
- **`equals` and `hashCode`:** two students with the same roll number count as the same student
- **Streams:** `max`, `average`, `filter` and `sorted` with a `Comparator` for options 4 to 7
- **`Optional`:** handling an empty list without null checks
- **Packages:** splitting the code into `model`, `repository` and `exception`

## Running it

You need JDK 21 or newer.

**In IntelliJ:** open the project and run `Main`.

**From the terminal:**

```bash
git clone https://github.com/unaben/student-management.git
cd student-management
javac -d out $(find src -name "*.java")
java -cp out Main
```

## Things to know

- Data lives in memory, so everything is gone when you exit. Saving to a file is the obvious next step.
- It's a learning project, so there are no tests yet.

## What's next

- Save and load students from a CSV file
- Add JUnit tests for the repository and the `Student` validation
- Build the next two practice projects: a bank account simulator and an inventory tracker