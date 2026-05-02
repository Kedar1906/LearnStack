package src.com.airtribe.learnstack.service;

import src.com.airtribe.learnstack.entity.Student;
import src.com.airtribe.learnstack.exception.EntityNotFoundException;
import src.com.airtribe.learnstack.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.Iterator;

public class StudentService {

    public void addStudent(ArrayList<Student> students,int id, String firstName, String lastname, String email, String batch, boolean active) throws InvalidInputException {
        for (Student s : students){
            if (s.getId() == id){
                System.out.println("Student with this ID already exists.");
                return;
            }
            if(s.getEmail().isEmpty() ||s.getEmail().isBlank()){
                students.add(new Student(id, firstName, lastname, batch, active));
                return;
            }

        }

        students.add(new Student(id, firstName, lastname, email, batch, active));


    }

    public void removeStudent(ArrayList<Student> student, int id) throws EntityNotFoundException {
        // Logic to remove a student using Iterator to avoid ConcurrentModificationException
        Iterator<Student> iterator = student.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getId() == id) {
                System.out.println("Student with ID " + id + " removed successfully.");
                iterator.remove();
                return;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found.");

    }

    public void updateStudent(ArrayList<Student> student, int id, String firstName, String lastname, String email, String batch, Boolean active) {
        // Use stream API to find student
        Student foundStudent = new Student();
        for (Student s : student) {
            if (s.getId() == id) {
                foundStudent = s;
                break;
            }
            else {
                foundStudent = null;
            }
        }

        if (foundStudent == null) {
            System.out.println("Student with this ID not found.");
            return;
        }

        // Only update if not null and not empty (for strings)
        if (firstName != null && !firstName.isEmpty()) {
            foundStudent.setFirstName(firstName);
        }

        if (lastname != null && !lastname.isEmpty()) {
            foundStudent.setLastName(lastname);
        }

        if (email != null && !email.isEmpty()) {
            foundStudent.setEmail(email);
        }

        if (batch != null && !batch.isEmpty()) {
            foundStudent.setBatch(batch);
        }

        // Only update active if not null
        if (active != null) {
            foundStudent.setActive(active);
        }

        System.out.println("Student with ID " + id + " updated successfully.");
    }


    public void listStudents(ArrayList<Student> student) {
        if(student.isEmpty()){
            System.out.println("No students found.");
            return;
        }
        for (Student s: student){
            s.getDisplayName();
        }
    }

    //method overloading to get student by id and name
    public void listStudents(ArrayList<Student> student, int id) {
        boolean found = false;
        for (Student s: student){
            if (s.getId()==id){
                s.getDisplayName();
                found = true;
            }
        }
        if (!found){
             System.out.println("Student with this id not found.");
        }
    }
}
