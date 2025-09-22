package edu.ccrm.service;

import edu.ccrm.domain.*;
import java.util.*;
import java.util.stream.Collectors;

public class DataService {
    private final Map<String, Student> students = new HashMap<>();
    private final Map<String, Course> courses = new HashMap<>();
    private final Map<Integer, Instructor> instructors = new HashMap<>();

    public void addStudent(Student student) { students.put(student.getRegNo(), student); }
    public void addCourse(Course course) { courses.put(course.getCode(), course); }
    public void addInstructor(Instructor instructor) { instructors.put(instructor.getId(), instructor); }

    public Optional<Student> findStudentByRegNo(String regNo) { return Optional.ofNullable(students.get(regNo)); }
    public Optional<Course> findCourseByCode(String code) { return Optional.ofNullable(courses.get(code)); }
    public Optional<Instructor> findInstructorById(int id) { return Optional.ofNullable(instructors.get(id)); }
    
    public Collection<Student> getAllStudents() { return students.values(); }
    public Collection<Course> getAllCourses() { return courses.values(); }
    public Collection<Instructor> getAllInstructors() { return instructors.values(); }

    public List<Course> filterCoursesByDepartment(String department) {
        return courses.values().stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public void printTranscript(String regNo) {
        findStudentByRegNo(regNo).ifPresentOrElse(student -> {
            System.out.println("\n--- TRANSCRIPT for " + student.getFullName() + " ---");
            double totalPoints = 0;
            int totalCredits = 0;
            for (Enrollment e : student.getEnrollments()) {
                System.out.printf("  - %s (%s): %s\n", e.getCourse().getTitle(), e.getCourse().getCode(), e.getGrade());
                if (e.getGrade().getPoint() > 0) {
                    totalPoints += e.getGrade().getPoint() * e.getCourse().getCredits();
                    totalCredits += e.getCourse().getCredits();
                }
            }
            double gpa = (totalCredits == 0) ? 0.0 : totalPoints / totalCredits;
            System.out.printf("GPA: %.2f\n", gpa);
            System.out.println("-------------------------------------");
        }, () -> System.out.println("Student not found."));
    }
}