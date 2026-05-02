package src.com.airtribe.learnstack.exception;

/**
 * Custom exception thrown when an entity (Student, Course, etc.) is not found
 */
public class EntityNotFoundException extends Exception {

    public EntityNotFoundException(String message) {
        super(message);
    }

}
