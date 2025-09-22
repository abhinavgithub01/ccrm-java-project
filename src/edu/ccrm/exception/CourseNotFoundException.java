// FILE: src/edu/ccrm/exception/CourseNotFoundException.java
package edu.ccrm.exception;

/**
 * A custom unchecked exception.
 */
public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(String message) {
        super(message);
    }
}
// END OF FILE: src/edu/ccrm/exception/CourseNotFoundException.java