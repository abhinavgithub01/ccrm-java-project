package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private final String regNo;
    private final LocalDate registrationDate;
    private final List<Enrollment> enrollments;
    private StudentStatus status;

    public Student(int id, String fullName, String email, String regNo) {
        super(id, fullName, email);
        this.regNo = regNo;
        this.registrationDate = LocalDate.now();
        this.enrollments = new ArrayList<>();
        this.status = StudentStatus.ACTIVE; // Default status
    }

    @Override
    public String getProfileDetails() {
        return String.format("Student Profile | Name: %s | Reg No: %s | Email: %s | Status: %s",
                getFullName(), this.regNo, getEmail(), this.status);
    }
    
    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
    }

    public String getRegNo() { return regNo; }
    public List<Enrollment> getEnrollments() { return enrollments; }
    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Student[ID=" + getId() + ", Name=" + getFullName() + ", RegNo=" + regNo + ", Status=" + status + "]";
    }
}