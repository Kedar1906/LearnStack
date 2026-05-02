package src.com.airtribe.learnstack.util;

public class idGenerator {
    private static int personIdCounter = 0;
    private static int courseIdCounter = 0;
    private static int enrollmentIdCounter = 0;

    public static int getNextStudentId() {
        return ++personIdCounter;
    }
    public static int getNextCourseId() {
        return ++courseIdCounter;
    }
    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }
}
