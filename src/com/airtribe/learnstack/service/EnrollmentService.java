package src.com.airtribe.learnstack.service;

import src.com.airtribe.learnstack.entity.Enrollment;
import src.com.airtribe.learnstack.enums.EnrollmentStatus;

import java.util.ArrayList;

public class EnrollmentService {
    public void enrollStudent(ArrayList<Enrollment> enrollment, int id, int studentId, int courseId, int enrollmentDate, EnrollmentStatus status) {
        for (Enrollment e : enrollment){
            if (e.getId() == id){
                System.out.println("Enrollment with this ID already exists.");
                return;
            }
        }
        enrollment.add(new Enrollment(id, studentId, courseId, enrollmentDate, status));

    }
    public void removeEnrollment(ArrayList<Enrollment> enrollment, int id) {
        for (Enrollment e : enrollment){
            if (e.getId() == id){
                enrollment.remove(e);
                return;
            }
        }
    }
     public void updateEnrollmentStatus(ArrayList<Enrollment> enrollment, int id,EnrollmentStatus status) {
        for (Enrollment e : enrollment){
            if (e.getId() == id){
                e.setStatus(status);
                return;
            }
        }

    }
     public void viewStudentEnrollment(ArrayList<Enrollment> enrollment, int studentId) {
            for (Enrollment e : enrollment) {
                if (e.getStudentId() == studentId) {
                    System.out.println("Enrollment ID: " + e.getId() + " | Student ID: " + e.getStudentId() + " | Course ID: " + e.getCourseId() + " | Enrollment Date: " + e.getEnrollmentDate() + " | Status: " + e.getStatus());
                }
            }
    }


}
