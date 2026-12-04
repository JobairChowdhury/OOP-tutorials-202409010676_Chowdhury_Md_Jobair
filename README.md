# Object-Oriented Programming Tutorials (Java)

**Assignment 1 – OOP Tutorial Portfolio**

| | |
|---|---|
| **Student Name** | CHOWDHURY MD JOBAIR |
| **Student ID** | 202409010676 |
| **Course** | BIT1123 Object Oriented Programming |
| **Lecturer** | Sir Nazmirul Izzad bin Nassir |
| **Faculty** | Faculty of Information Technology |
| **University** | City University Malaysia, Cyberjaya Campus |
| **Repository** | OOP-tutorials-202409010676_Chowdhury_Md_Jobair |

---

## About the Course

BIT1123 Object Oriented Programming (OOP) introduces the main ideas behind building programs out of objects instead of one long list of instructions. Using Java, the course covers classes and objects, encapsulation, inheritance, polymorphism and abstraction, and then moves on to practical topics like collections, file handling and building a simple graphical user interface (GUI). Along the way we also learn to use Git and GitHub to manage and share our code.

This repository collects all the tutorial work I completed from Week 1 to Week 10.

---

## Repository Structure

```
OOP-tutorials-202409010676_Chowdhury_Md_Jobair/
│
├── README.md
├── myreport.pdf
│
├── tutorial_1/     Week 1 & 2  – Java basics, first class and object
│   ├── HelloWorld.java
│   ├── StudentGrade.java
│   ├── Main.java
│   └── Student.java
│
├── tutorial_2/     Week 3 & 4  – Inheritance and method overriding
│   ├── Person.java
│   ├── Student.java
│   ├── Lecturer.java
│   └── Main.java
│
├── tutorial_3/     Week 5      – Encapsulation (getters and setters)
│   ├── Student.java
│   ├── Main.java
│   └── documentation.txt
│
├── tutorial_4/     Week 6      – Superclass and subclass (protected, super)
│   ├── Employee.java
│   ├── Lecturer.java
│   └── Main.java
│
├── tutorial_5/     Week 7      – Abstraction (abstract class)
│   ├── Appliances.java
│   └── Main.java
│
├── tutorial_6/     Week 8 & 9  – ArrayList and file handling
│   ├── Main.java
│   └── task.txt
│
└── tutorial_7/     Week 10     – GUI with Java Swing
    ├── Questions.java
    └── QuizBattleGUI.java
```

---

## Tutorial Summary (Week 1 – 10)

| Tutorial | Week | Topic | What I built |
|---|---|---|---|
| **Tutorial 1** | 1 | Getting started with Java & GitHub | Set up the GitHub repository and wrote my first programs: `HelloWorld` and a `StudentGrade` calculator that reads a mark with `Scanner` and gives a grade using `if-else`. |
| | 2 | Classes and objects | Created a `Student` class with attributes, a constructor and methods (`displayInfo`, `study`, `takeExam`), then made a `Student` object in `Main`. |
| **Tutorial 2** | 3 – 4 | Inheritance & polymorphism | A `Person` superclass with `Student` and `Lecturer` subclasses. Each one overrides `introduce()`, so the same method call prints a different message. |
| **Tutorial 3** | 5 | Encapsulation | A Student Information System where all variables are `private` and can only be accessed through getters and setters. Added an extra `programme` variable and answered the theory questions in `documentation.txt`. |
| **Tutorial 4** | 6 | Inheritance with `protected` and `super` | An `Employee` superclass and a `Lecturer` subclass that reuses the ID and name using `super()` and adds its own `subject` and `department`. |
| **Tutorial 5** | 7 | Abstraction | A Smart Home Appliance system with an abstract `Appliance` class and an abstract `operate()` method, implemented by `WashingMachine`, `Refrigerator`, `AirConditioner` and `Television`. |
| **Tutorial 6** | 8 – 9 | ArrayList & file I/O | A simple to-do list that stores tasks in an `ArrayList`, saves them to `task.txt` with `BufferedWriter`, and loads them back with `BufferedReader`. |
| **Tutorial 7** | 10 | GUI programming | A "Programming Quiz Battle" window built with Java Swing (`JFrame`, `JLabel`, `JButton`) and an `ActionListener` that checks the answer when a button is clicked. |

---

## Technologies Used

- **Java** (JDK 25 – Eclipse Temurin)
- **Java Swing** – for the GUI in Tutorial 7
- **Visual Studio Code** with the Extension Pack for Java
- **Git** – version control (`clone`, `add`, `commit`, `push`)
- **GitHub** – hosting the repository
- **Windows Terminal / PowerShell** – compiling and running programs

---

## How to Run the Projects

**Requirements:** JDK 11 or newer installed (`java -version` and `javac -version` should both work).

1. Clone the repository:
   ```bash
   git clone https://github.com/JobairChowdhury/OOP-tutorials-202409010676_Chowdhury_Md_Jobair.git
   cd OOP-tutorials-202409010676_Chowdhury_Md_Jobair
   ```

2. Go into the tutorial folder you want to run, compile, and run the main class:

   | Folder | Commands |
   |---|---|
   | `tutorial_1` | `javac *.java` → `java HelloWorld` / `java StudentGrade` / `java Main` |
   | `tutorial_2` | `javac *.java` → `java Main` |
   | `tutorial_3` | `javac *.java` → `java Main` |
   | `tutorial_4` | `javac *.java` → `java Main` |
   | `tutorial_5` | `javac *.java` → `java Main` |
   | `tutorial_6` | `javac Main.java` → `java Main` |
   | `tutorial_7` | `javac *.java` → `java QuizBattleGUI` (opens a window) |

   Example:
   ```bash
   cd tutorial_2
   javac *.java
   java Main
   ```

---

## Reflection Summary

Working through these tutorials step by step really helped me understand OOP instead of just memorising the definitions. At the start, even small things like setting up Java and running a program from the terminal took me a while, but by the end I was comfortable compiling, testing and pushing my code with Git.

The concepts started to make sense once I saw them in my own programs. Inheritance clicked when the `Student` and `Lecturer` classes reused everything from `Person` with just a few lines, and polymorphism made sense when the same `introduce()` call printed different results. Encapsulation showed me why data should be protected, and abstraction showed how a common interface can hide the details of how each object works. The later tutorials on file handling and Swing were the most fun, because the programs started to feel like real applications.

The biggest challenges were small mistakes that stopped the code from compiling, and getting used to Git and GitHub. I learned to read error messages carefully and test each part before moving on. Going forward, I want to build bigger projects that combine all of these concepts, and learn more about databases and GUI design in Java.
