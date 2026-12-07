<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&height=240&color=0:667eea,100:764ba2&text=Student%20Grade%20Manager&fontColor=ffffff&fontSize=48&fontAlignY=38&animation=fadeIn&desc=Java%20OOP%20%7C%20Encapsulation%20%7C%20Grade%20Logic&descSize=18&descAlignY=58" alt="Student Grade Manager banner" />

<a href="https://git.io/typing-svg">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=22&duration=3000&pause=1000&color=F7C948&center=true&vCenter=true&width=720&lines=Create+students+with+a+clean+constructor;Protect+your+data+with+Encapsulation;Update+grades+on+the+fly;Pass+or+Fail+%E2%80%94+decided+in+one+call;From+A+to+F+%E2%80%94+instant+grade+letters" alt="Typing animation" />
</a>

<br/>

![Java](https://img.shields.io/badge/Java-21%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigm-OOP-8A2BE2?style=for-the-badge)
![Encapsulation](https://img.shields.io/badge/Encapsulation-Applied-2ea44f?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)
![Made with](https://img.shields.io/badge/Made%20with-%E2%98%95%20Java-orange?style=for-the-badge)

<br/>

**A small, clean Java project that models a student, updates grades, and decides who passes — and with what letter.**

[✨ Features](#-features) •
[🧩 Class Diagram](#-class-diagram) •
[🚀 Getting Started](#-getting-started) •
[🖥️ Demo Output](#️-demo-output) •
[🗺️ Roadmap](#️-roadmap)

</div>

---

## 📖 About

**Student Grade Manager** is a beginner-friendly Java project that demonstrates core **Object-Oriented Programming** ideas through a simple, real-life example: managing students and their grades.

Each `Student` holds a **name**, an **ID** and a **grade**. From there you can display the student's info, update the grade, check whether the student passed, and get the final grade letter.

> 💡 All fields are `private` and accessed only through getters/setters, and every method reuses them — a textbook example of **encapsulation**.

---

## ✨ Features

| | Feature | Description |
|:-:|---|---|
| 🎓 | **Student creation** | Build a student with name, ID and grade using a constructor |
| 📋 | **Display info** | Pretty, multi-line summary of a student |
| 🔄 | **Update grade** | Change the grade and get a confirmation message |
| ✅ | **Pass / Fail check** | Passing mark is **60** or above |
| 🏅 | **Grade letter** | Converts a numeric grade into **A – F** |
| 🔒 | **Encapsulation** | Private fields + public getters/setters |

---

## 🧩 Class Diagram

```mermaid
classDiagram
    class Student {
        -String name
        -int studentId
        -double grade
        +Student(String name, int studentId, double grade)
        +getName() String
        +setName(String name) void
        +getStudentId() int
        +setStudentId(int studentId) void
        +getGrade() double
        +setGrade(double grade) void
        +displayInfo() String
        +updateGrade(double newGrade) String
        +isPassed() String
        +getGradeLetter() String
    }
    class Main {
        +main() void
    }
    Main ..> Student : creates and uses
```

---

## 🏅 Grading Scale

| Letter | Range | Level | Result |
|:-:|:-:|---|:-:|
| 🏆 **A** | `90 – 100` | `██████████` | ✅ Passed |
| 🥈 **B** | `80 – 89` | `████████░░` | ✅ Passed |
| 🥉 **C** | `70 – 79` | `███████░░░` | ✅ Passed |
| 📘 **D** | `60 – 69` | `██████░░░░` | ✅ Passed |
| ❌ **F** | `below 60` | `███░░░░░░░` | ❌ Failed |

### 🔀 Decision Flow

```mermaid
flowchart TD
    S([🎓 getGradeLetter]) --> A{"grade ≥ 90 ?"}
    A -- Yes --> LA["🏆 A"]
    A -- No --> B{"grade ≥ 80 ?"}
    B -- Yes --> LB["🥈 B"]
    B -- No --> C{"grade ≥ 70 ?"}
    C -- Yes --> LC["🥉 C"]
    C -- No --> D{"grade ≥ 60 ?"}
    D -- Yes --> LD["📘 D"]
    D -- No --> LF["❌ F"]

    style LA fill:#2ea44f,color:#fff,stroke:none
    style LB fill:#3fb950,color:#fff,stroke:none
    style LC fill:#d29922,color:#fff,stroke:none
    style LD fill:#db6d28,color:#fff,stroke:none
    style LF fill:#da3633,color:#fff,stroke:none
```

---

## 🔁 Program Flow

```mermaid
sequenceDiagram
    autonumber
    participant M as 🖥️ main()
    participant A as 👨‍🎓 Ali
    participant S as 👩‍🎓 Sara

    M->>A: new Student("Ali", 101, 75)
    M->>S: new Student("Sara", 102, 45)
    M->>A: displayInfo()
    M->>S: displayInfo()
    M->>A: updateGrade(60)
    M->>S: updateGrade(11)
    M->>A: isPassed()
    A-->>M: Ali Passed ✅
    M->>S: isPassed()
    S-->>M: Sara Failed ❌
    M->>A: getGradeLetter()
    A-->>M: Ali D
    M->>S: getGradeLetter()
    S-->>M: Sara F
```

---

## 🚀 Getting Started

### 📦 Requirements

- ☕ **JDK 21 or newer**
- 💡 On **JDK 25+** the `void main()` style used here works out of the box. On **JDK 21–24** it is a preview feature, so add `--enable-preview` (see below).

### 📁 Project Structure

```text
📦 student-grade-manager
 ┣ 📜 Main.java        ← entry point (void main)
 ┣ 📜 Student.java     ← the Student class
 ┗ 📜 README.md
```

### ▶️ Run it

**1️⃣ Clone the repository**

```bash
git clone https://github.com/YOUR_USERNAME/student-grade-manager.git
cd student-grade-manager
```

**2️⃣ Compile & run**

```bash
# JDK 25+
javac Main.java Student.java
java Main
```

<details>
<summary>⚙️ <b>Using JDK 21 – 24? (click to expand)</b></summary>

<br/>

Replace `21` with your JDK version:

```bash
javac --enable-preview --release 21 Main.java Student.java
java --enable-preview Main
```

</details>

---

## 🖥️ Demo Output

```text
Student Name: Ali
Student ID: 101
Grade: 75.0
================================
Student Name: Sara
Student ID: 102
Grade: 45.0
================================
Upgraded Grade Of Ali is: 60.0
Upgraded Grade Of Sara is: 11.0
================================
Ali Passed
Sara Failed
================================
Ali D
Sara F
```

### 📊 Results at a glance

| Student | ID | Start grade | Updated grade | Status | Letter |
|---|:-:|:-:|:-:|:-:|:-:|
| 👨‍🎓 **Ali** | 101 | 75.0 | 60.0 | ✅ Passed | **D** |
| 👩‍🎓 **Sara** | 102 | 45.0 | 11.0 | ❌ Failed | **F** |

---

## 🔍 Code Highlights

<details>
<summary>🧱 <b>Student.java — fields & constructor</b></summary>

<br/>

```java
public class Student {
    private String name;
    private int studentId;
    private double grade;

    public Student(String name, int studentId, double grade) {
        this.name = name;
        this.studentId = studentId;
        this.grade = grade;
    }
    // getters & setters ...
}
```

</details>

<details>
<summary>⚙️ <b>Student.java — behaviour methods</b></summary>

<br/>

```java
public String displayInfo(){
    return "Student Name: " + getName() + "\n" +
            "Student ID: " + getStudentId() + "\n"+
            "Grade: " + getGrade();
}

public String updateGrade(double newGrade){
    setGrade(newGrade);
    return "Upgraded Grade Of " + getName() + " is: " + getGrade();
}

public String isPassed(){
    if(getGrade() >= 60){
        return getName() + " Passed";
    } else {
        return getName() + " Failed";
    }
}

public String getGradeLetter(){
    String letter;
    if (getGrade() >= 90)      letter = "A";
    else if (getGrade() >= 80) letter = "B";
    else if (getGrade() >= 70) letter = "C";
    else if (getGrade() >= 60) letter = "D";
    else                       letter = "F";

    return getName() + " " + letter;
}
```

</details>

<details>
<summary>🖥️ <b>Main.java — entry point</b></summary>

<br/>

```java
void main() {
    Student student1 = new Student("Ali" , 101 , 75);
    Student student2 = new Student("Sara" , 102 , 45);

    //DisplayInfo of Students
    System.out.println(student1.displayInfo());
    System.out.println("================================");
    System.out.println(student2.displayInfo());
    System.out.println("================================");

    // After Update Grade
    System.out.println(student1.updateGrade(60));
    System.out.println(student2.updateGrade(11));
    System.out.println("================================");

    //Passed or Failed
    System.out.println(student1.isPassed());
    System.out.println(student2.isPassed());
    System.out.println("================================");

    //Final result of the assessment
    System.out.println(student1.getGradeLetter());
    System.out.println(student2.getGradeLetter());
}
```

</details>

---

## 🧠 What I Practiced

| Concept | Where it shows up |
|---|---|
| 🔒 **Encapsulation** | `private` fields with public getters/setters |
| 🏗️ **Constructors** | `Student(String, int, double)` and the `this` keyword |
| ♻️ **Method reuse** | Methods call `getName()` / `getGrade()` instead of touching fields directly |
| 🔀 **Conditional logic** | `if / else if / else` chain for letter grades |
| 🧵 **String building** | Formatted output with `+` concatenation |
| 🆕 **Modern Java** | Instance `void main()` without boilerplate |

---

## 🗺️ Roadmap

- [x] Student class with encapsulation
- [x] Display, update, pass/fail and letter grade
- [ ] Validate grade range (`0 – 100`)
- [ ] Override `toString()` for cleaner printing
- [ ] Store many students in an `ArrayList<Student>`
- [ ] Calculate class average, highest and lowest grade
- [ ] Read input from the console with `Scanner`
- [ ] Replace letter `String` with an `enum`
- [ ] Add JUnit tests

---

## 🤝 Contributing

Ideas and improvements are welcome!

1. 🍴 Fork the project
2. 🌿 Create your branch: `git checkout -b feature/amazing-idea`
3. 💾 Commit your changes: `git commit -m "Add amazing idea"`
4. 📤 Push the branch: `git push origin feature/amazing-idea`
5. 🔃 Open a Pull Request

---

<div align="center">

### 👤 Author

**[Your Name](https://github.com/XalidShikhverdiyev)**

⭐ If you liked this project, give it a star — it makes my day!

<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:764ba2,100:667eea&section=footer&reversal=true" alt="footer wave" />

</div>
