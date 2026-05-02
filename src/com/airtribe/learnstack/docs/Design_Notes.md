# LearnStack - Design Notes

## 1. Why ArrayList Instead of Array?

### Key Reasons:

**Dynamic Size Management:**
- ArrayLists grow dynamically as needed, while arrays have fixed sizes
- In LearnStack, we don't know in advance how many students, courses, or enrollments we'll have and Using `new ArrayList<>()` allows us to add items without knowing the final count

**Example Usage:**
```java
// In Main.java
ArrayList<Student> students = new ArrayList<>();  // No size limit
ArrayList<Course> courses = new ArrayList<>();    // Can grow as needed
ArrayList<Enrollment> enrollments = new ArrayList<>();
```

**Advantages in Our Project:**
- Easy to add new students/courses using `add()` method
- Can iterate using enhanced for-loop
- Built-in methods for removal, searching, and manipulation
- No need to manually shift elements when removing items (Iterator handles this)

**Built-in Methods Used:**
- `isEmpty()` - Check if list is empty before operations
- `iterator()` - Used in `StudentService.removeStudent()` to avoid ConcurrentModificationException
- `add()` - Add new entities
- `remove()` - Remove entities

**Array Alternative Problems:**
```java
// If we used arrays, we'd need:
Student[] students = new Student[100];  // Fixed size
int count = 0;  // Track count manually
// Adding: if (count >= students.length) resize the array manually
// This becomes tedious and error-prone
```

---

## 2. Static Members and Their Usage

### Where We Use Static Members:
**In `idGenerator.java`:**


### Why We Use Static Here:

**1. Shared Across All Instances:**
- Static counters are shared across the entire application
- Every time `getNextStudentId()` is called, it increments the same counter
- Without static, each instance would have its own counter (incorrect for ID generation)
- We call `idGenerator.getNextStudentId()` without creating an object
- Mitigates the risk of duplicate IDs across different instances


---

## 3. Inheritance and Benefits

### how Inheritance Implemented:
- We have a base class `Person` that contains common properties (id, firstName, lastName) and methods (getId(), getDisplayName())
- `Student` and `Trainer` classes extend `Person`, inheriting its properties and methods
- Both Student and Trainer can override `getDisplayName()` to provide specific display formats
    Person (Parent Class)
      ├── Student
      └── Trainer


### Benefits Gained from Inheritance:

**1. Code Reuse:**
- Common properties (id, firstName, lastName) are in Person once
- Both Student and Trainer inherit these without duplication
- Without inheritance: we'd copy-paste these fields in both classes

**2. Consistency:**
- Ensures consistent structure across Student and Trainer classes
- Easier maintenance: change Person, and it affects both children

**3. Polymorphism:**
- Both Student and Trainer have their own `getDisplayName()` implementation
- Overriding allows customized behavior while maintaining the same interface
- Each displays relevant information (Student shows batch & email, Trainer shows expertise)

**5. Extensibility:**
- If we add more person types (like Admin, Guest), they can extend Person
- All would automatically inherit the common properties
- Easy to add new features to all person types at once

---

## 4. Clean Code Practices Implemented

### Method Naming Conventions:
- ✅ `addStudent()` - Clear action verb
- ✅ `removeStudent()` - Descriptive action
- ✅ `updateStudent()` - Meaningful name
- ✅ `listStudents()` - Clear intent
- ✅ `getDisplayName()` - Shows it returns display data
- ✅ `isStudentExists()` - Boolean method with is/has prefix

### Method Length:
- Methods are kept focused and reasonably sized
- Service methods handle specific operations (add, remove, update, list)
- UI methods (studentManagement, courseManagement) are organized by concern
- Validation logic separated into helper methods (isStudentExists, isCourseExists)

### Exception Handling:
- Custom exceptions used: `EntityNotFoundException`, `InvalidInputException`
- Try-catch blocks properly wrap user input
- Meaningful error messages displayed to users

### Package Organization:
```
entity/     - Data classes (Student, Course, Enrollment, Person)
service/    - Business logic (StudentService, CourseService)
ui/         - User interface (Main.java)
util/       - Utilities (idGenerator)
exception/  - Custom exceptions
enums/      - Enumerations (EnrollmentStatus)
docs/       - Documentation
```

---

## 5. Design Patterns Used

### Service Pattern:
- Separate Service classes handle business logic
- StudentService, CourseService, EnrollmentService manage operations
- UI (Main.java) calls services, not directly manipulating data

### Validation Pattern:
- Helper methods validate IDs before operations
- Prevents invalid enrollments (student/course must exist)
- Centralized validation logic

### Iterator Pattern:
- Used in removeStudent() to safely iterate and remove
- Avoids ConcurrentModificationException

---

### Method Overloading:
listStudents() method is overloaded to allow listing all students or filtering by batch. 
This provides flexibility in how we display student information without needing separate method names for each case.
