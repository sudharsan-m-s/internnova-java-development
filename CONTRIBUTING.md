# Contributing

Thank you for your interest in improving the Student Management System.

## Repository Setup

```powershell
git clone https://github.com/sudharsan-m-s/internnova-java-development.git
cd internnova-java-development\Student-Management-System
```

The project lives in the `Student-Management-System` folder inside the repository.

## Java Requirements

- JDK installed with `javac` and `java` on the PATH (check with `java -version`).

## Running the Application

```powershell
javac -d out src/studentmanagement/model/*.java src/studentmanagement/storage/*.java src/studentmanagement/service/*.java src/studentmanagement/threads/*.java src/studentmanagement/Main.java
java -cp out studentmanagement.Main
```

## Suggested Coding Practices

- Keep code in the existing packages (`model`, `service`, `storage`, `threads`).
- Use meaningful class, method and variable names; follow Java naming conventions.
- Keep fields private and expose them through methods (encapsulation).
- Handle exceptions rather than letting the program crash on bad input.
- Add short comments where logic is not obvious.
- Do not commit compiled output (`out/`).
- Manually test every menu option affected by your change.

## Submitting Improvements

1. Fork the repository and create a branch: `git checkout -b feature/short-description`.
2. Make and test your changes.
3. Commit with a clear message: `git commit -m "Describe the change"`.
4. Push the branch and open a pull request describing what changed and how you tested it.
