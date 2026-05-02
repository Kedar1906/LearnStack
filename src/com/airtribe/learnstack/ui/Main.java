package src.com.airtribe.learnstack.ui;

import src.com.airtribe.learnstack.entity.*;
import src.com.airtribe.learnstack.service.StudentService;
import src.com.airtribe.learnstack.service.CourseService;
import src.com.airtribe.learnstack.service.EnrollmentService;
import src.com.airtribe.learnstack.enums.EnrollmentStatus;
import src.com.airtribe.learnstack.util.idGenerator;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();
        ArrayList<Enrollment> enrollments = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean input = true;

try {
    while (input) {
        try {
            System.out.println("***Welcome to LearnStack! Please select an option***");
            System.out.println("====================================================");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Courses");
            System.out.println("3. Manage Enrollments");
            System.out.println("4. Exit");
            System.out.print("Enter your choice:");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            if (choice == 1) {
                studentManagement(students, sc);
            } else if (choice == 2) {
                courseManagement(courses, sc);
            } else if (choice == 3) {
                enrollmentManagement(enrollments, students, courses, sc);
            } else if (choice == 4) {
                System.out.println("Exiting LearnStack. Goodbye!");
                input = false;
            } else {
                System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
        } catch (Exception e) {
            System.out.println("xxxx Invalid input. Please enter a valid number (1-4). xxxx");
            sc.nextLine(); // Clear the buffer
            // Continue the loop to ask again
        }
    }
}finally {
        sc.close();
}
    }

    private static void studentManagement(ArrayList<Student> students, Scanner sc) {
        try {
            System.out.println();
            System.out.println("*****Student Management*****");
            System.out.println("============================");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Update Student");
            System.out.println("4. List Students");
            System.out.print("Enter your choice:");
            int studentChoice = sc.nextInt();
            sc.nextLine(); // Consume newline
            if (studentChoice == 1) {
                try {
                    System.out.print("Enter first name:");
                    String firstName = sc.nextLine();
                    System.out.print("Enter last name:");
                    String lastName = sc.nextLine();
                    System.out.print("Enter email:");
                    String email = sc.nextLine();
                    System.out.print("Enter batch:");
                    String batch = sc.nextLine();
                    System.out.print("Is the student active? (true/false):");
                    boolean active = sc.nextBoolean();
                    StudentService studentService = new StudentService();
                    studentService.addStudent(students, idGenerator.getNextStudentId(), firstName, lastName, email, batch, active);
                    System.out.println("Student added successfully!");
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Invalid Input Error adding student: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else if (studentChoice == 2) {
                try {
                    if (students.isEmpty()) {
                        System.out.println("No students available to remove.");
                        return;
                    }
                    System.out.print("Enter student ID to remove:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    StudentService studentService = new StudentService();
                    studentService.removeStudent(students, id);
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Error removing student: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else if (studentChoice == 3) {
                try {
                    if (students.isEmpty()) {
                        System.out.println("No students available to update.");
                        return;
                    }
                    System.out.print("Enter student ID to update:");
                    int id = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    System.out.print("Enter new first name (or press Enter to skip):");
                    String firstName = sc.nextLine();
                    System.out.print("Enter new last name (or press Enter to skip):");
                    String lastName = sc.nextLine();
                    System.out.print("Enter new email (or press Enter to skip):");
                    String email = sc.nextLine();
                    System.out.print("Enter new batch (or press Enter to skip):");
                    String batch = sc.nextLine();
                    System.out.print("Is the student active? (true/false or press Enter to skip):");
                    String activeInput = sc.nextLine();
                    Boolean active = activeInput.isEmpty() ? null : Boolean.parseBoolean(activeInput);
                    StudentService studentService = new StudentService();
                    studentService.updateStudent(students, id, firstName, lastName, email, batch, active);
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Invalid Input Error updating student: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else if (studentChoice == 4) {
                try {
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                        return;
                    }
                    System.out.print("Do you want to filter by ID? (yes/no):");
                    if (sc.nextLine().equalsIgnoreCase("yes")) {
                        System.out.print("Enter student ID to filter:");
                        int id = sc.nextInt();
                        sc.nextLine();
                        StudentService studentService = new StudentService();
                        studentService.listStudents(students, id);
                    } else {
                        StudentService studentService = new StudentService();
                        System.out.println("\n*****All Students*****");
                        studentService.listStudents(students);
                    }
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Error listing students: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        } catch (Exception e) {
            System.out.println("xxxx Error: " + e.getMessage() + " xxxx");
            sc.nextLine();
        }
    }

    private static void courseManagement(ArrayList<Course> courses, Scanner sc) {
        try {
            System.out.println();
            System.out.println("*****Course Management*****");
            System.out.println("============================");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Activate/Deactivate Course");
            System.out.print("Enter your choice:");
            int courseChoice = sc.nextInt();
            sc.nextLine(); // Consume newline
            if (courseChoice == 1) {
                try {
                    System.out.print("Enter course name:");
                    String name = sc.nextLine();
                    System.out.print("Enter course description:");
                    String description = sc.nextLine();
                    System.out.print("Enter duration (in weeks):");
                    String durationinWeeks = sc.nextLine();
                    System.out.print("Is the course active? (true/false):");
                    boolean active = sc.nextBoolean();
                    CourseService courseService = new CourseService();
                    courseService.addCourse(courses, idGenerator.getNextCourseId(), name, description, durationinWeeks, active);
                    System.out.println("Course added successfully!");
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Invalid Input Error adding course: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else if (courseChoice == 2) {
                try {
                    CourseService courseService = new CourseService();
                    if (courses.isEmpty()) {
                        System.out.println("No courses found.");
                    } else {
                        System.out.println("\n*****All Courses*****");
                        courseService.listCourses(courses);
                    }
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Error listing courses: " + e.getMessage() + " xxxx");
                    return;
                }
            } else if (courseChoice == 3) {
                try {
                    System.out.print("Enter course ID to update status:");
                    int courseId = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    System.out.print("Activate course? (true/false):");
                    boolean courseStatus = sc.nextBoolean();
                    CourseService courseService = new CourseService();
                    courseService.updateCourseStatus(courses, courseId, courseStatus);
                    System.out.println("Course status updated successfully!");
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Invalid Input Error updating course status: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        } catch (Exception e) {
            System.out.println("xxxx Error: " + e.getMessage() + " xxxx");
            sc.nextLine();
        }
    }
    private static void enrollmentManagement(ArrayList<Enrollment> enrollments, ArrayList<Student> students, ArrayList<Course> courses, Scanner sc) {
        try {
            System.out.println();
            System.out.println("*****Enrollment Management*****");
            System.out.println("================================");
            System.out.println("1. Enroll a Student in a Course");
            System.out.println("2. View Enrollments for a Student");
            System.out.println("3. Mark Enrollment as Completed/Cancelled");
            System.out.print("Enter your choice:");
            int enrollmentChoice = sc.nextInt();
            sc.nextLine(); // Consume newline
            if (enrollmentChoice == 1) {
                try {
                    System.out.print("Enter student ID:");
                    int studentId = sc.nextInt();
                    System.out.print("Enter course ID:");
                    int courseId = sc.nextInt();
                    System.out.print("Enter enrollment date (YYYYMMDD format or number):");
                    int enrollmentDate = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    
                    // Validate student ID
                    if (!isStudentExists(students, studentId)) {
                        System.out.println("xxxx Student with ID " + studentId + " not found. xxxx");
                        return;
                    }
                    
                    // Validate course ID
                    if (!isCourseExists(courses, courseId)) {
                        System.out.println("xxxx Course with ID " + courseId + " not found. xxxx");
                        return;
                    }
                    
                    System.out.println("Select enrollment status: 1=ACTIVE, 2=COMPLETED, 3=CANCELED");
                    System.out.print("Enter status choice:");
                    int statusChoice = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    EnrollmentStatus status = EnrollmentStatus.ACTIVE; // Default
                    if (statusChoice == 1) {
                        status = EnrollmentStatus.ACTIVE;
                    } else if (statusChoice == 2) {
                        status = EnrollmentStatus.COMPLETED;
                    } else if (statusChoice == 3) {
                        status = EnrollmentStatus.CANCELED;
                    } else {
                        System.out.println("Invalid status choice. Setting to ACTIVE.");
                        status = EnrollmentStatus.ACTIVE;
                    }
                    EnrollmentService enrollmentService = new EnrollmentService();
                    enrollmentService.enrollStudent(enrollments, idGenerator.getNextEnrollmentId(), studentId, courseId, enrollmentDate, status);
                    System.out.println("Student enrolled successfully!");
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Invalid Input Error enrolling student: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else if (enrollmentChoice == 2) {
                try {
                    if (enrollments.isEmpty()) {
                        System.out.println("No enrollments found.");
                        return;
                    }
                    System.out.print("Enter student ID to view enrollments:");
                    int studentId = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    EnrollmentService enrollmentService = new EnrollmentService();
                    System.out.println("\n*****Enrollments for Student ID: " + studentId + "*****");
                    enrollmentService.viewStudentEnrollment(enrollments, studentId);
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Error viewing enrollments: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else if (enrollmentChoice == 3) {
                try {
                    if (enrollments.isEmpty()) {
                        System.out.println("No enrollments available to update.");
                        return;
                    }
                    System.out.print("Enter enrollment ID to update status:");
                    int enrollmentId = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    
                    // Validate enrollment ID exists
                    if (!isEnrollmentExists(enrollments, enrollmentId)) {
                        System.out.println("xxxx Enrollment with ID " + enrollmentId + " not found. xxxx");
                        return;
                    }
                    
                    System.out.println("Select new status: 1=ACTIVE, 2=COMPLETED, 3=CANCELED");
                    System.out.print("Enter status choice:");
                    int statusChoice = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    EnrollmentStatus status = EnrollmentStatus.ACTIVE; // Default
                    if (statusChoice == 1) {
                        status = EnrollmentStatus.ACTIVE;
                    } else if (statusChoice == 2) {
                        status = EnrollmentStatus.COMPLETED;
                    } else if (statusChoice == 3) {
                        status = EnrollmentStatus.CANCELED;
                    } else {
                        System.out.println("Invalid status choice. Setting to ACTIVE.");
                        status = EnrollmentStatus.ACTIVE;
                    }
                    EnrollmentService enrollmentService = new EnrollmentService();
                    enrollmentService.updateEnrollmentStatus(enrollments, enrollmentId, status);
                    System.out.println("Enrollment status updated successfully!");
                    return;
                } catch (Exception e) {
                    System.out.println("xxxx Invalid Input Error updating enrollment status: " + e.getMessage() + " xxxx");
                    sc.nextLine(); // Clear the buffer
                    return;
                }
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        } catch (Exception e) {
            System.out.println("xxxx Error: " + e.getMessage() + " xxxx");
            sc.nextLine();
        }
    }

    // Validation helper methods
    private static boolean isStudentExists(ArrayList<Student> students, int studentId) {
        for (Student s : students) {
            if (s.getId() == studentId) {
                return true;
            }
        }
        return false;
    }

    private static boolean isCourseExists(ArrayList<Course> courses, int courseId) {
        for (Course c : courses) {
            if (c.getId() == courseId) {
                return true;
            }
        }
        return false;
    }

    private static boolean isEnrollmentExists(ArrayList<Enrollment> enrollments, int enrollmentId) {
        for (Enrollment e : enrollments) {
            if (e.getId() == enrollmentId) {
                return true;
            }
        }
        return false;
    }


}
