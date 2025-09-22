package edu.ccrm.cli;

import edu.ccrm.domain.*;
import edu.ccrm.exception.MaxCreditLimitExceededException;
import edu.ccrm.io.FileService;
import edu.ccrm.service.DataService;
import edu.ccrm.service.EnrollmentService;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CliManager {
    private final Scanner scanner = new Scanner(System.in);
    private final DataService dataService = new DataService();
    private final EnrollmentService enrollmentService = new EnrollmentService(dataService);
    private final FileService fileService = new FileService();

    public void start() {
        // Load some initial data for demonstration
        dataService.addInstructor(new Instructor(1, "Dr. Alan Turing", "aturing@uni.edu", "Computer Science"));
        dataService.addCourse(new Course.CourseBuilder("CS101", "Intro to Algorithms").inDepartment("Computer Science").build());

        MAIN_LOOP: // Labeled jump example
        while (true) {
            printMainMenu();
            switch (getIntInput()) {
                case 1: showStudentMenu(); break;
                case 2: showCourseMenu(); break;
                case 3: showEnrollmentMenu(); break;
                case 4: showFileMenu(); break;
                case 0: break MAIN_LOOP;
                default: System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
    }
    
    // --- MENU DISPLAY METHODS ---
    private void printMainMenu() {
        System.out.println("\n--- CCRM Main Menu ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment & Grading");
        System.out.println("4. File Operations");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private void showStudentMenu() {
        while (true) {
            System.out.println("\n-- Student Menu --");
            System.out.println("1. Add New Student");
            System.out.println("2. List All Students");
            System.out.println("3. Find Student by Reg No");
            System.out.println("9. Back to Main Menu");
            System.out.print("Select an option: ");
            switch (getIntInput()) {
                case 1: handleAddStudent(); break;
                case 2: dataService.getAllStudents().forEach(System.out::println); break;
                case 3: handlePrintProfile(); break;
                case 9: return;
                default: System.out.println("Invalid option.");
            }
        }
    }
    
    private void showCourseMenu() {
        while (true) {
            System.out.println("\n-- Course Menu --");
            System.out.println("1. Add New Course");
            System.out.println("2. List All Courses");
            System.out.println("3. Assign Instructor to Course");
            System.out.println("9. Back to Main Menu");
            System.out.print("Select an option: ");
            switch (getIntInput()) {
                case 1: handleAddCourse(); break;
                case 2: dataService.getAllCourses().forEach(System.out::println); break;
                case 3: handleAssignInstructor(); break;
                case 9: return;
                default: System.out.println("Invalid option.");
            }
        }
    }
    
    private void showEnrollmentMenu() {
        while (true) {
            System.out.println("\n-- Enrollment & Grading Menu --");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. Assign Grade");
            System.out.println("3. View Student Transcript");
            System.out.println("9. Back to Main Menu");
            System.out.print("Select an option: ");
            switch (getIntInput()) {
                case 1: handleEnrollStudent(); break;
                case 2: handleAssignGrade(); break;
                case 3: handleViewTranscript(); break;
                case 9: return;
                default: System.out.println("Invalid option.");
            }
        }
    }
    
    private void showFileMenu() {
        while (true) {
            System.out.println("\n-- File Operations Menu --");
            System.out.println("1. Import Students from CSV");
            System.out.println("2. Export All Data to CSV");
            System.out.println("3. Create Backup of Exported Data");
            System.out.println("9. Back to Main Menu");
            System.out.print("Select an option: ");
            switch (getIntInput()) {
                case 1: fileService.importData(dataService, "students.csv", "courses.csv"); break;
                case 2: fileService.exportData(dataService); break;
                case 3: fileService.backupData(); break;
                case 9: return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    // --- HANDLER METHODS ---
    private void handleAddStudent() {
        System.out.print("Enter Student ID (number): "); int id = getIntInput();
        System.out.print("Enter Full Name: "); String name = scanner.nextLine();
        System.out.print("Enter Email: "); String email = scanner.nextLine();
        System.out.print("Enter Registration Number: "); String regNo = scanner.nextLine();
        dataService.addStudent(new Student(id, name, email, regNo));
        System.out.println("Student added successfully!");
    }
    
    private void handlePrintProfile() {
        System.out.print("Enter registration number: "); String regNo = scanner.nextLine();
        dataService.findStudentByRegNo(regNo)
            .ifPresentOrElse(s -> System.out.println(s.getProfileDetails()),
                             () -> System.out.println("Student not found."));
    }

    private void handleAddCourse() {
        System.out.print("Enter Course Code: "); String code = scanner.nextLine();
        System.out.print("Enter Course Title: "); String title = scanner.nextLine();
        System.out.print("Enter Department: "); String dept = scanner.nextLine();
        dataService.addCourse(new Course.CourseBuilder(code, title).inDepartment(dept).build());
        System.out.println("Course added successfully!");
    }

    private void handleAssignInstructor() {
        System.out.print("Enter Course Code: "); String code = scanner.nextLine();
        System.out.print("Enter Instructor ID: "); int id = getIntInput();
        dataService.findCourseByCode(code).ifPresent(course -> {
            dataService.findInstructorById(id).ifPresent(instructor -> {
                course.setInstructor(instructor);
                System.out.println("Instructor assigned successfully.");
            });
        });
    }
    
    private void handleEnrollStudent() {
        System.out.print("Enter Student Reg No: "); String regNo = scanner.nextLine();
        System.out.print("Enter Course Code: "); String code = scanner.nextLine();
        try {
            enrollmentService.enrollStudent(regNo, code);
        } catch (MaxCreditLimitExceededException | RuntimeException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    private void handleAssignGrade() {
        System.out.print("Enter Student Reg No: "); String regNo = scanner.nextLine();
        System.out.print("Enter Course Code: "); String code = scanner.nextLine();
        System.out.print("Enter Grade (S, A, B, C, D, E, F): "); String gradeStr = scanner.nextLine();
        try {
            Grade grade = Grade.valueOf(gradeStr.toUpperCase());
            enrollmentService.assignGrade(regNo, code, grade);
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid grade entered.");
        }
    }

    private void handleViewTranscript() {
        System.out.print("Enter registration number: "); String regNo = scanner.nextLine();
        dataService.printTranscript(regNo);
    }
    
    // --- UTILITY METHODS ---
    private int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1; // Return an invalid option
        }
    }
}