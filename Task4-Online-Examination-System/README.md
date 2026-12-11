# Task 4 – Online Examination System

## Introduction
A console-based Java Online Examination System developed for the Oasis Infobyte Java Development Internship (OIBSIP). A student logs in, answers Java multiple-choice questions, and receives an automatically calculated result. The timer can submit the exam when time expires.

## Objectives
- Practise object-oriented Java programming.
- Implement authentication, MCQ handling, countdown timing, and result calculation.
- Demonstrate safe manual and automatic submission.

## Features
- Student login with credential validation (maximum three attempts).
- Eleven Java MCQs, each with four options.
- Answer selection and unanswered-question support.
- Live countdown timer; default duration is five minutes.
- Automatic submission at zero and manual submission using `S`.
- Safe exit using `E` without submitting.
- Result summary with attempted, correct, wrong, unanswered, marks, percentage, and pass/fail.
- Submitted answers cannot be changed.

## Technologies Used
- Java (JDK 8 or later; JDK 11+ recommended)
- Visual Studio Code
- Java standard library: `ArrayList`, `Scanner`, and `ScheduledExecutorService`

## OOP Concepts Used
- **Classes and objects:** Student, Question, Exam, Result, Authentication, TimerManager, and Main.
- **Encapsulation:** fields are private and accessed through methods.
- **Constructors:** initialize objects and validate question/exam data.
- **Abstraction:** exam, authentication, and timer responsibilities are separated.
- **Collections:** `ArrayList` stores students and questions.
- **Exception handling:** invalid duration and answer input are handled.
- **Multithreading:** a scheduled background thread updates the countdown and triggers automatic submission.

## Complete Folder Structure
```text
Task4-Online-Examination-System/
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── Question.java
│   ├── Exam.java
│   ├── Result.java
│   ├── Authentication.java
│   └── TimerManager.java
├── screenshots/
│   └── README.md
├── README.md
├── .gitignore
└── run.bat
```

### File and Folder Purposes
- `src/`: Java source code.
- `Main.java`: console user interface, login flow, exam loop, and result display.
- `Student.java`: student identity and private login data.
- `Question.java`: question text, four options, and answer checking.
- `Exam.java`: question collection, answer storage, submission lock, and scoring.
- `Result.java`: immutable result summary.
- `Authentication.java`: validates the sample student credentials.
- `TimerManager.java`: background countdown and time-expiry callback.
- `screenshots/`: location for genuine screenshots captured by the student.
- `screenshots/README.md`: screenshot capture guidance.
- `README.md`: project documentation and run instructions.
- `.gitignore`: excludes generated and IDE-specific files.
- `run.bat`: compiles and launches the program on Windows.

## Sample Login Credentials
```text
Username: student101
Password: java123
```
The credentials are hard-coded for this learning/demo project. Do not use this authentication design for a production system.

## Install Java
1. Install a JDK (JDK 11 or later recommended) from a trusted distribution such as Eclipse Temurin or Oracle JDK.
2. Complete the installer and configure `JAVA_HOME` if needed.
3. Add the JDK `bin` directory to your Windows `PATH`.
4. Open a new terminal and verify:
   ```powershell
   java -version
   javac -version
   ```

## Open in Visual Studio Code
1. Extract the ZIP file.
2. Open VS Code.
3. Select **File → Open Folder** and choose `Task4-Online-Examination-System`.
4. If prompted, install Microsoft's **Extension Pack for Java**.
5. Open the integrated terminal using **Terminal → New Terminal**.

## Compile Instructions (PowerShell)
Run these commands from the project root:
```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Path src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $sources
```

## Execution Instructions
```powershell
java -cp out Main
```
The default duration is 300 seconds (5 minutes). For a short timer test, pass the duration in seconds:
```powershell
java -cp out Main 15
```
On Windows, you can also double-click `run.bat` or run `.
un.bat` from PowerShell. The batch file accepts an optional duration, for example `.
un.bat 15`.

### Exam Controls
- Enter `1`, `2`, `3`, or `4` to select an option.
- Enter `0` to leave the current question unanswered.
- Enter `S` to submit early.
- Enter `E` to exit safely without submitting.

## Sample Output
```text
========================================
       ONLINE EXAMINATION SYSTEM
========================================
Username: student101
Password: java123

Welcome, Abhinaya! Your examination is ready.
There are 11 questions. Enter 1-4 to answer, 0 to leave unanswered.
Enter S to submit early, or E to exit without submitting.

Q1. Which keyword is used to create a class in Java?
1. class
2. define
3. struct
4. new
Your answer (0-4, S, E): 1

========== EXAMINATION RESULT ==========
Student name       : Abhinaya
Total questions    : 11
Attempted questions: 1
Correct answers    : 1
Wrong answers      : 0
Unanswered         : 10
Total marks        : 1/11
Percentage         : 9.09%
Status             : FAIL
========================================
```
The countdown messages and exact interaction timing vary during a real run.

## Testing Details
The project was compiled and exercised before packaging. Checks covered:
- Compilation of all seven Java source files.
- Successful and unsuccessful authentication.
- Four-option question structure and answer selection.
- Correct, incorrect, and unanswered scoring.
- Manual submission and rejection of answer changes afterward.
- Automatic submission after a short timer expires.
- Timer shutdown after manual or automatic submission.

## Conclusion
This project demonstrates a beginner-friendly, object-oriented Java examination workflow with timed submission and automatic result calculation. Add genuine screenshots from your own run before uploading if your internship evaluator expects visual evidence.
