# LearnStack - Course Management System

## 📋 Project Description

**LearnStack** is a Java-based course management system that allows you to manage students, courses, and enrollments efficiently. 
The system provides a user-friendly command-line interface to perform CRUD operations on students, create and manage courses, and handle student enrollments with different statuses.

### Key Features:
- **Student Management**: Add, remove, update, and list students
- **Course Management**: Create courses, view all courses, activate/deactivate courses
- **Enrollment Management**: Enroll students in courses, view enrollments, update enrollment status
- **ID Generation**: Automatic unique ID generation for students, courses, and enrollments
- **Validation**: Validates student and course existence before creating enrollments
- **Exception Handling**: Custom exceptions for error management (EntityNotFoundException, InvalidInputException)
- **Object-Oriented Design**: Uses inheritance, encapsulation, and polymorphism

### Technology Stack:
- **Language**: Java
- **Data Structure**: ArrayList for dynamic data management
- **Design Patterns**: Service Pattern, Iterator Pattern, Validation Pattern
- **Architecture**: Layered architecture (Entity, Service, UI, Utility)

---

## 🏗️ Project Structure

```
LearnStack/
├── README.md
├── SCANNER_EXPLANATION.md
├── WHY_CLOSE_SCANNER.md
├── docs/
│   ├── JVM_Basics.md
│   ├── Setup_Instructions.md
│   └── Design_Notes.md (Architecture & Design Decisions)
└── src/
    ├── HelloWorld.java
    └── com/airtribe/learnstack/
        ├── entity/
        │   ├── Person.java (Parent class)
        │   ├── Student.java
        │   ├── Trainer.java
        │   ├── Course.java
        │   └── Enrollment.java
        ├── service/
        │   ├── StudentService.java
        │   ├── CourseService.java
        │   └── EnrollmentService.java
        ├── ui/
        │   └── Main.java
        ├── util/
        │   └── idGenerator.java
        ├── exception/
        │   ├── EntityNotFoundException.java
        │   └── InvalidInputException.java
        └── enums/
            └── EnrollmentStatus.java
```

---

## 📊 Class Diagram

```
                    ┌─────────────────┐
                    │     Person      │
                    │─────────────────│
                    │ - id: int       │
                    │ - firstName     │
                    │ - lastName      │
                    │─────────────────│
                    │ + getId()       │
                    │ + getDisplayName() │
                    └────────┬────────┘
                             │ inherits
                    ┌────────┴────────┐
                    │                 │
            ┌───────▼────────┐   ┌───▼────────┐
            │    Student     │   │  Trainer   │
            │────────────────│   │────────────│
            │ - email        │   │ - email    │
            │ - batch        │   │ - expertise│
            │ - active       │   │────────────│
            │────────────────│   │ + getEmail()│
            │ + getId()      │   │ + getExpertise()│
            │ + getEmail()   │   │ + getDisplayName()│
            │ + getBatch()   │   └────────────┘
            │ + isActive()   │
            │ + getDisplayName() │
            └────────────────┘

            ┌─────────────────┐        ┌──────────────┐
            │    Course       │        │  Enrollment  │
            │─────────────────│        │──────────────│
            │ - id: int       │        │ - id: int    │
            │ - name: String  │        │ - studentId  │
            │ - description   │        │ - courseId   │
            │ - duration      │        │ - date       │
            │ - active: bool  │        │ - status     │
            │─────────────────│        │──────────────│
            │ + getId()       │◄───────┤ + getStudentId()│
            │ + getName()     │        │ + getCourseId()│
            │ + setActive()   │        │ + getStatus()│
            │ + displayCourse()│       │ + setStatus()│
            └─────────────────┘        └──────────────┘

            ┌──────────────────────┐
            │  EnrollmentStatus    │ (Enum)
            │──────────────────────│
            │ ACTIVE               │
            │ COMPLETED            │
            │ CANCELED             │
            └──────────────────────┘

Service Classes (handle business logic):
┌──────────────────┐  ┌──────────────────┐  ┌──────────────────────┐
│ StudentService   │  │ CourseService    │  │ EnrollmentService    │
│──────────────────│  │──────────────────│  │──────────────────────│
│ + addStudent()   │  │ + addCourse()    │  │ + enrollStudent()    │
│ + removeStudent()│  │ + listCourses()  │  │ + removeEnrollment() │
│ + updateStudent()│  │ + updateStatus() │  │ + updateStatus()     │
│ + listStudents() │  │                  │  │ + viewStudentEnroll()│
└──────────────────┘  └──────────────────┘  └──────────────────────┘

Utilities:
┌─────────────────────────────────────┐
│      idGenerator (Static)           │
│─────────────────────────────────────│
│ - personIdCounter: static int       │
│ - courseIdCounter: static int       │
│ - enrollmentIdCounter: static int   │
│─────────────────────────────────────│
│ + getNextStudentId(): static int    │
│ + getNextCourseId(): static int     │
│ + getNextEnrollmentId(): static int │
└─────────────────────────────────────┘

UI Layer:
┌──────────────────┐
│   Main.java      │
│──────────────────│
│ Main method calls│
│ Management methods│
│ Validation methods│
└──────────────────┘
```

---

## 🚀 How to Compile and Run

### Prerequisites:
- **Java Development Kit (JDK)**: Version 21 or higher installed
- **Environment Variables**: Ensure `JAVA_HOME` is set and `javac` and `java` commands are available in the terminal
- **Command Line Interface**: Terminal or Command Prompt

### Step 1: Compile the Project

Navigate to the project root directory and compile all Java files:

```bash
cd c:\github\projects\LearnStack
javac -d out src\com\airtribe\learnstack\entity\*.java src\com\airtribe\learnstack\service\*.java src\com\airtribe\learnstack\ui\*.java src\com\airtribe\learnstack\util\*.java src\com\airtribe\learnstack\exception\*.java src\com\airtribe\learnstack\enums\*.java
```

**Or compile everything at once (PowerShell):**
```powershell
javac -d out $(Get-ChildItem -Path src -Recurse -Include *.java | ForEach-Object { $_.FullName })
```

**Or compile everything at once (Command Prompt):**
```cmd
for /r src %f in (*.java) do javac -d out "%f"
```

### Step 2: Run the Application

Navigate to the output directory and run the main class:

```bash
cd out
java src.com.airtribe.learnstack.ui.Main
```

### Step 3: Using the Application

Once the application starts, you'll see a menu:

```
***Welcome to LearnStack! Please select an option***
====================================================
1. Manage Students
2. Manage Courses
3. Manage Enrollments
4. Exit
Enter your choice:
```

#### **1. Manage Students** (Option 1):
   - **1.1 Add Student**: Enter first name, last name, email, batch, and active status
   - **1.2 Remove Student**: Enter student ID to remove
   - **1.3 Update Student**: Enter student ID and fields to update
   - **1.4 List Students**: View all students or filter by ID

#### **2. Manage Courses** (Option 2):
   - **2.1 Add Course**: Enter course name, description, duration, and active status
   - **2.2 View All Courses**: Display all courses in the system
   - **2.3 Activate/Deactivate Course**: Change course status by ID

#### **3. Manage Enrollments** (Option 3):
   - **3.1 Enroll a Student**: Select student ID, course ID, date, and status
     - ⚠️ **Validation**: System validates student and course exist before enrolling
   - **3.2 View Enrollments**: View all enrollments for a specific student
   - **3.3 Update Enrollment Status**: Change enrollment status (ACTIVE, COMPLETED, CANCELED)

### Example Workflow:

```bash
1. Add a Student (choose option 1 → 1)
   - Enter name: John
   - Enter batch: Batch2024
   - Student gets ID: 1

2. Add a Course (choose option 2 → 1)
   - Enter course name: Java Basics
   - Course gets ID: 1

3. Enroll Student (choose option 3 → 1)
   - Enter student ID: 1 (validates it exists)
   - Enter course ID: 1 (validates it exists)
   - Enrollment gets ID: 1

4. View Enrollments (choose option 3 → 2)
   - Enter student ID: 1
   - See all enrollments for student 1
```

---

## 📝 Key Features Explained

### Automatic ID Generation:
- Each student, course, and enrollment gets a unique auto-incrementing ID
- No manual ID input required
- Uses static counters in `idGenerator` class

### Validation:
- Before enrolling a student, system validates:
  - Does the student ID exist in the student list?
  - Does the course ID exist in the course list?
- Prevents orphaned enrollments

### Exception Handling:
- **EntityNotFoundException**: Thrown when trying to remove/update non-existent entity
- **InvalidInputException**: Thrown for invalid input data
- Proper error messages guide user action

### Data Persistence Note:
- ⚠️ Data is stored in memory (ArrayLists) only
- Data is lost when application exits
- For persistence, consider implementing a database layer

---

## 📚 Design Documentation

For detailed information about architectural decisions, see [docs/Design_Notes.md](docs/Design_Notes.md):
- Why ArrayList instead of Arrays
- Use of Static Members in ID generation
- Inheritance hierarchy and benefits
- Clean Code practices

---

## 🎓 Learning Outcomes

This project demonstrates:
- ✅ Object-Oriented Programming (OOP) principles
- ✅ Inheritance and Polymorphism
- ✅ Exception Handling
- ✅ ArrayList usage for dynamic collections
- ✅ Service Pattern for business logic
- ✅ Encapsulation and Data Hiding
- ✅ Validation and Error Handling
- ✅ Command-line UI design

---


## 📧 Support

For questions or issues, please refer to:
- `docs/JVM_Basics.md` - Java and JVM fundamentals
- `docs/Setup_Instructions.md` - Environment setup guide
- `docs/Design_Notes.md` - Architecture and design decisions

---

## 📄 License

This project is created for educational purposes as part of Airtribe training program.

---

**Happy Learning! 🎉**