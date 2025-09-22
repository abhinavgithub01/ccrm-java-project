// FILE: src/edu/ccrm/exception/MaxCreditLimitExceededException.java
package edu.ccrm.exception;

/**
 * A custom checked exception, forcing the caller to handle it.
 */
public class MaxCreditLimitExceededException extends Exception {
    public MaxCreditLimitExceededException(String message) {
        super(message);
    }
}
// END OF FILE: src/edu/ccrm/exception/MaxCreditLimitExceededException.java