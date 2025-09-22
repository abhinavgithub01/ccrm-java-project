// FILE: src/edu/ccrm/service/EnrollmentService.java
package edu.ccrm.service;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.exception.CourseNotFoundException;
import edu.ccrm.exception.MaxCreditLimitExceededException;

public class EnrollmentService {
    private final DataService dataService;

    public EnrollmentService(DataService dataService) {
        this.dataService = dataService;
    }
    
    /**
     * Demonstrates use of 'throws' for a checked exception and 'throw' for an unchecked one.
     */
    public void enrollStudent(String regNo, String courseCode) throws MaxCreditLimitExceededException {
        // Use of Optional and lambda expression for cleaner null checks
        Student student = dataService.findStudentByRegNo(regNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + regNo));
        
        Course course = dataService.findCourseByCode(courseCode)
                .orElseThrow(() -> new CourseNotFoundException("Course not found: " + courseCode));

        // Business rule check
        int currentCredits = student.getEnrollments().stream()
                                    .mapToInt(e -> e.getCourse().getCredits())
                                    .sum();
        
        if (currentCredits + course.getCredits() > AppConfig.MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException("Cannot enroll. Max credit limit of "
                    + AppConfig.MAX_CREDITS_PER_SEMESTER + " would be exceeded.");
        }

        Enrollment newEnrollment = new Enrollment(student, course);
        student.addEnrollment(newEnrollment);
        System.out.printf("Success: %s enrolled in %s.\n", student.getFullName(), course.getTitle());
    }
    
    public void assignGrade(String regNo, String courseCode, Grade grade) {
        dataService.findStudentByRegNo(regNo).ifPresent(student -> {
            student.getEnrollments().stream()
                .filter(e -> e.getCourse().getCode().equals(courseCode))
                .findFirst()
                .ifPresentOrElse(
                    enrollment -> {
                        enrollment.setGrade(grade);
                        System.out.printf("Grade %s assigned to %s for course %s.\n", grade, student.getFullName(), courseCode);
                    },
                    () -> System.out.println("Error: Student is not enrolled in that course.")
                );
        });
    }
}
// END OF FILE: src/edu/ccrm/service/EnrollmentService.java
