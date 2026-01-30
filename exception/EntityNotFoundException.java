package exception;

/**
 * Custom exception thrown when an entity (Student, Course, Enrollment) is not found
 */
public class EntityNotFoundException extends Exception {
    
    public EntityNotFoundException(String message) {
        super(message);
    }
    
    public EntityNotFoundException(String entityType, String id) {
        super(entityType + " not found with ID: " + id);
    }
}
