package src.com.airtribe.learnstack.entity;

import src.com.airtribe.learnstack.enums.EnrollmentStatus;

public class Enrollment {
    private int id;
    private int studentId;
    private int courseId;
    private int enrollmentDate;
    private EnrollmentStatus status;

    public Enrollment(int id, int studentId, int courseId, int enrollmentDate, EnrollmentStatus status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public int getId() {
        return this.id;
    }

     public int getStudentId() {
        return this.studentId;
    }

     public int getCourseId() {
        return this.courseId;
    }

     public int getEnrollmentDate() {
        return this.enrollmentDate;
    }

     public EnrollmentStatus getStatus() {
        return this.status;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    public void setEnrollmentDate(int enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setId(int id) {
        this.id = id;
    }
}
