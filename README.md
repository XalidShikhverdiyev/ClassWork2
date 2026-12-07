<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&height=290&color=0:0f0c29,100:302b63&text=STUDENT%20GRADE%20MANAGER&fontColor=F7C948&fontSize=50&fontAlignY=36&animation=twinkling&desc=A%20JAVA%20OOP%20MOTION%20PICTURE&descSize=20&descAlignY=56" alt="Student Grade Manager - a Java OOP motion picture" />

<a href="https://git.io/typing-svg">
  <img src="https://readme-typing-svg.demolab.com?font=Orbitron&weight=700&size=24&duration=3500&pause=1200&color=F7C948&background=0f0c29&center=true&vCenter=true&width=820&height=70&lines=In+a+world+where+grades+can+change...;one+class+protects+every+student.;ENCAPSULATION+IS+COMING.;Now+showing+in+your+terminal." alt="Trailer voice-over" />
</a>

<br/><br/>

![Genre](https://img.shields.io/badge/GENRE-OOP%20Drama-8A2BE2?style=for-the-badge)
![Language](https://img.shields.io/badge/LANGUAGE-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Rated](https://img.shields.io/badge/RATED-P%20for%20Passing-2ea44f?style=for-the-badge)
![Runtime](https://img.shields.io/badge/RUNTIME-1%20main%28%29-0969da?style=for-the-badge)
![Release](https://img.shields.io/badge/RELEASE-DEC%202026-da3633?style=for-the-badge)
![Budget](https://img.shields.io/badge/BUDGET-Infinite%20%E2%98%95-6f4e37?style=for-the-badge)

<br/>

<a href="#trailer">🎞️ Trailer</a> •
<a href="#cast">🎭 Cast</a> •
<a href="#plot">📜 Plot</a> •
<a href="#scenes">🏅 Scenes</a> •
<a href="#behind-the-scenes">🎥 Behind the Scenes</a> •
<a href="#premiere">🍿 Premiere</a> •
<a href="#reviews">⭐ Reviews</a> •
<a href="#sequel">🔮 Sequel</a> •
<a href="#credits">🎬 Credits</a>

</div>

<br/>

> 🎬 **Synopsis —** Two students. One class. A handful of grades that refuse to stay the same.
> *Student Grade Manager* is a small Java project that models a student, updates their grade, decides who passes, and hands out the final letter, all while keeping the data safely locked behind **encapsulation**.

<br/>

<a id="trailer"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:ff512f,100:dd2476&text=ACT%20I%20%7C%20THE%20TRAILER&fontColor=ffffff&fontSize=36&fontAlignY=38&animation=twinkling&section=header" alt="Act I - The Trailer" />

*Press play. The program runs itself. (Condensed trailer cut.)*

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&size=16&duration=1200&pause=500&color=7EE787&background=0D1117&multiline=true&repeat=true&width=640&height=380&lines=%24+javac+Main.java+Student.java;%24+java+Main;Student+Name%3A+Ali;Student+ID%3A+101;Grade%3A+75.0;Upgraded+Grade+Of+Ali+is%3A+60.0;Upgraded+Grade+Of+Sara+is%3A+11.0;Ali+Passed;Sara+Failed;Ali+D;Sara+F" alt="Animated terminal showing the program output" />
</div>

<br/>

<a id="cast"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:4e54c8,100:8f94fb&text=ACT%20II%20%7C%20THE%20CAST&fontColor=ffffff&fontSize=36&fontAlignY=38&animation=twinkling&section=header" alt="Act II - The Cast" />

*Meet the characters who make the story happen.*

| 🦸 `Student` | 👨‍🎓 `Ali` | 👩‍🎓 `Sara` | 🎬 `Main` |
|:-:|:-:|:-:|:-:|
| **The Hero** | **The Hopeful** | **The Underdog** | **The Director** |
| Guards its data behind `private` fields | ID `101` · starts at `75.0` | ID `102` · starts at `45.0` | Calls `void main()` and runs the whole show |
| Can display, update, judge and grade | Falls to `60.0` · lands a **D** | Falls to `11.0` · gets an **F** | Creates both students and calls every method |

</div>

### 🧩 Meet the hero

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

<br/>

<a id="plot"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:11998e,100:38ef7d&text=ACT%20III%20%7C%20THE%20PLOT&fontColor=ffffff&fontSize=36&fontAlignY=38&animation=twinkling&section=header" alt="Act III - The Plot" />

*⚠️ Spoiler alert: somebody fails.*
</div>

### 🔄 The life of a student

```mermaid
stateDiagram-v2
    direction LR
    [*] --> Enrolled : new Student
    Enrolled --> Displayed : displayInfo
    Displayed --> GradeUpdated : updateGrade
    GradeUpdated --> Passed : grade at least 60
    GradeUpdated --> Failed : grade below 60
    Passed --> Graded : getGradeLetter
    Failed --> Graded : getGradeLetter
    Graded --> [*]
```

### 🎞️ The full script, scene by scene

```mermaid
sequenceDiagram
    autonumber
    participant M as 🎬 main()
    participant A as 👨‍🎓 Ali
    participant S as 👩‍🎓 Sara

    M->>A: new Student("Ali", 101, 75)
    M->>S: new Student("Sara", 102, 45)
    M->>A: displayInfo()
    M->>S: displayInfo()
    Note over A,S: ⚡ The plot twist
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

### 🎭 Emotional journeys

```mermaid
journey
    title Ali's journey through the program
    section Act I - Enrollment
      Created with grade 75: 5: Ali
      Info displayed: 4: Ali
    section Act II - Plot twist
      Grade updated to 60: 2: Ali
    section Act III - Verdict
      Passed with 60 or more: 4: Ali
      Final letter D: 3: Ali
```

```mermaid
journey
    title Sara's journey through the program
    section Act I - Enrollment
      Created with grade 45: 3: Sara
      Info displayed: 3: Sara
    section Act II - Plot twist
      Grade updated to 11: 1: Sara
    section Act III - Verdict
      Failed below 60: 1: Sara
      Final letter F: 1: Sara
```

<br/>

<a id="scenes"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:f7971e,100:ffd200&text=ACT%20IV%20%7C%20THE%20SCENES&fontColor=24243e&fontSize=36&fontAlignY=38&animation=twinkling&section=header" alt="Act IV - The Scenes" />

*Every grade gets its own scene. Here is the rulebook.*

<img src="https://readme-typing-svg.demolab.com?font=Orbitron&weight=700&size=22&duration=2200&pause=900&color=F7C948&background=0f0c29&center=true&vCenter=true&width=720&height=70&lines=NOW+SHOWING%3A+A+%E2%80%94+90+and+above;NOW+SHOWING%3A+B+%E2%80%94+80+to+89;NOW+SHOWING%3A+C+%E2%80%94+70+to+79;NOW+SHOWING%3A+D+%E2%80%94+60+to+69;NOW+SHOWING%3A+F+%E2%80%94+below+60" alt="Grade reel" />

<br/><br/>

| Letter | Range | Power level | Verdict |
|:-:|:-:|:-:|:-:|
| 🏆 **A** | `90 – 100` | `██████████` | ✅ Passed |
| 🥈 **B** | `80 – 89` | `████████░░` | ✅ Passed |
| 🥉 **C** | `70 – 79` | `███████░░░` | ✅ Passed |
| 📘 **D** | `60 – 69` | `██████░░░░` | ✅ Passed |
| ❌ **F** | `below 60` | `███░░░░░░░` | ❌ Failed |

</div>

### 🔀 How the verdict is decided

```mermaid
flowchart TD
    S([🎬 getGradeLetter]) --> A{"grade ≥ 90 ?"}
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

<br/>

<a id="behind-the-scenes"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:00c6ff,100:0072ff&text=ACT%20V%20%7C%20BEHIND%20THE%20SCENES&fontColor=ffffff&fontSize=34&fontAlignY=38&animation=twinkling&section=header" alt="Act V - Behind the Scenes" />

*How the magic was made.*
</div>

### 🛠️ The hero's abilities

| Method | Returns | What it does |
|---|:-:|---|
| `Student(name, studentId, grade)` | — | 🏗️ Builds a new student |
| `getName()` / `setName()` | `String` / `void` | 🔑 Reads or changes the name |
| `getStudentId()` / `setStudentId()` | `int` / `void` | 🔑 Reads or changes the ID |
| `getGrade()` / `setGrade()` | `double` / `void` | 🔑 Reads or changes the grade |
| `displayInfo()` | `String` | 📋 Name, ID and grade on three lines |
| `updateGrade(newGrade)` | `String` | 🔄 Sets a new grade and confirms it |
| `isPassed()` | `String` | ✅ `Passed` if grade ≥ 60, otherwise `Failed` |
| `getGradeLetter()` | `String` | 🏅 Name plus the letter `A` – `F` |

### 📂 The scripts

<details>
<summary>🦸 <b>Student.java</b> — the hero</summary>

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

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

}
```

</details>

<details>
<summary>🎬 <b>Main.java</b> — the director</summary>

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

### 🧠 Skills unlocked

| Concept | Where it shows up |
|---|---|
| 🔒 **Encapsulation** | `private` fields with public getters and setters |
| 🏗️ **Constructors** | `Student(String, int, double)` and the `this` keyword |
| ♻️ **Method reuse** | Methods call `getName()` and `getGrade()` instead of touching fields directly |
| 🔀 **Conditional logic** | `if / else if / else` chain for letter grades |
| 🧵 **String building** | Formatted output with `+` concatenation |
| 🆕 **Modern Java** | Instance `void main()` without class boilerplate |

<br/>

<a id="premiere"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:ee0979,100:ff6a00&text=ACT%20VI%20%7C%20PREMIERE%20NIGHT&fontColor=ffffff&fontSize=34&fontAlignY=38&animation=twinkling&section=header" alt="Act VI - Premiere Night" />

*Grab your popcorn. Here is how to watch it on your own machine.* 🍿
</div>

### 🎟️ Tickets (requirements)

- ☕ **JDK 21 or newer**
- 💡 On **JDK 25+** the `void main()` style works out of the box. On **JDK 21 – 24** it is a preview feature, see the note below.

### 🗂️ Film set

```text
📦 student-grade-manager
 ┣ 📜 Main.java        ← the director (void main)
 ┣ 📜 Student.java     ← the hero
 ┗ 📜 README.md        ← you are here
```

### ▶️ Lights, camera, action

```bash
# 1️⃣ Get the film reels
git clone https://github.com/YOUR_USERNAME/student-grade-manager.git
cd student-grade-manager

# 2️⃣ Compile
javac Main.java Student.java

# 3️⃣ Roll!
java Main
```

<details>
<summary>⚙️ <b>Using JDK 21 – 24?</b> Click for the preview flags</summary>

<br/>

Replace `21` with your JDK version:

```bash
javac --enable-preview --release 21 Main.java Student.java
java --enable-preview Main
```

</details>

### 🎞️ Full-length screening (real output)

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

<br/>

<a id="reviews"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:8e2de2,100:4a00e0&text=ACT%20VII%20%7C%20THE%20REVIEWS&fontColor=ffffff&fontSize=34&fontAlignY=38&animation=twinkling&section=header" alt="Act VII - The Reviews" />

*What the (entirely fictional) critics are saying.*

| 🎭 Star | ⭐ Rating | 📰 Critic says |
|:-:|:-:|---|
| 👨‍🎓 **Ali** | ⭐⭐☆☆☆ | *"A narrow escape. Barely cleared the passing mark."* — The Grade Gazette |
| 👩‍🎓 **Sara** | ⭐☆☆☆☆ | *"A dramatic fall from 45 to 11. We expect a comeback in the sequel."* — Cinema Compile |

### 💰 Box office

| 📊 Stat | 🎬 Result |
|:-:|:-:|
| Classes | `2` |
| Objects created | `2` |
| Methods in `Student` | `10` + constructor |
| Pass rate | `50%` (1 of 2) |
| Average final grade | `35.5` |

</div>

<br/>

<a id="sequel"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:0f2027,100:2c5364&text=ACT%20VIII%20%7C%20THE%20SEQUEL&fontColor=F7C948&fontSize=34&fontAlignY=38&animation=twinkling&section=header" alt="Act VIII - The Sequel" />

### 🔮 STUDENT GRADE MANAGER 2: *THE COLLECTION STRIKES BACK*

*Coming soon to a terminal near you.*
</div>

- [x] 🎬 Student class with encapsulation
- [x] 📋 Display, update, pass/fail and letter grade
- [ ] 🛡️ Validate the grade range (`0 – 100`)
- [ ] 🖨️ Override `toString()` for cleaner printing
- [ ] 📚 Store many students in an `ArrayList<Student>`
- [ ] 📈 Class average, highest and lowest grade
- [ ] ⌨️ Read input from the console with `Scanner`
- [ ] 🔤 Replace the letter `String` with an `enum`
- [ ] 🧪 Add JUnit tests

<br/>

<a id="credits"></a>
<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&height=140&color=0:ffd200,100:f7971e&text=ROLL%20CREDITS&fontColor=24243e&fontSize=40&fontAlignY=38&animation=twinkling&section=header" alt="Roll credits" />

| 🎬 Role | 👤 Name |
|:-:|:-:|
| **Directed by** | [Your Name](https://github.com/YOUR_USERNAME) |
| **Written by** | [Your Name](https://github.com/YOUR_USERNAME) |
| **Starring** | `Ali`, `Sara` and `Student` |
| **Music by** | `System.out.println()` |
| **Special thanks** | Coffee ☕ and the JVM |

<br/>

![Audience](https://komarev.com/ghpvc/?username=YOUR_USERNAME&label=AUDIENCE&color=F7C948&style=for-the-badge)

</div>

### 🤝 Join the production crew

1. 🍴 Fork the project
2. 🌿 Create your branch: `git checkout -b feature/amazing-idea`
3. 💾 Commit your changes: `git commit -m "Add amazing idea"`
4. 📤 Push the branch: `git push origin feature/amazing-idea`
5. 🔃 Open a Pull Request

<details>
<summary>🤫 <b>Post-credits scene</b> (wait for it...)</summary>

<br/>

The villain of the sequel is invalid input. Right now `setGrade(-50)` is accepted without complaint. A first line of defence could look like this:

```java
public void setGrade(double grade) {
    if (grade < 0 || grade > 100) {
        throw new IllegalArgumentException("Grade must be between 0 and 100");
    }
    this.grade = grade;
}
```

*To be continued...* 🎬

</details>

<br/>

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Orbitron&weight=700&size=22&duration=3000&pause=1200&color=F7C948&background=0f0c29&center=true&vCenter=true&width=620&height=70&lines=THANKS+FOR+WATCHING;SEE+YOU+IN+THE+SEQUEL;%E2%AD%90+STAR+THIS+REPO+IF+YOU+ENJOYED+IT" alt="Closing message" />

<img src="https://capsule-render.vercel.app/api?type=waving&height=200&color=0:302b63,100:0f0c29&text=THE%20END&fontColor=F7C948&fontSize=48&fontAlignY=62&animation=twinkling&section=footer" alt="The end" />

</div>
