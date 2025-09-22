package edu.ccrm.domain;

public class Course {
    private final String code;
    private final String title;
    private final int credits;
    private final Semester semester;
    private final String department;
    private Instructor instructor;

    private Course(CourseBuilder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.semester = builder.semester;
        this.department = builder.department;
        this.instructor = builder.instructor;
    }
    
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public Semester getSemester() { return semester; }
    public String getDepartment() { return department; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    @Override
    public String toString() {
        String instructorName = (instructor != null) ? instructor.getFullName() : "Not Assigned";
        return String.format("Course[Code=%s, Title='%s', Dept=%s, Credits=%d, Instructor=%s]",
                code, title, department, credits, instructorName);
    }

    public static class CourseBuilder {
        private final String code;
        private final String title;
        private int credits = 3;
        private Semester semester;
        private String department;
        private Instructor instructor;

        public CourseBuilder(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public CourseBuilder withCredits(int credits) {
            this.credits = credits;
            return this;
        }

        public CourseBuilder forSemester(Semester semester) {
            this.semester = semester;
            return this;
        }

        public CourseBuilder inDepartment(String department) {
            this.department = department;
            return this;
        }
        
        public CourseBuilder taughtBy(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public Course build() {
            assert code != null && !code.trim().isEmpty() : "Course code is required.";
            assert credits > 0 && credits < 10 : "Credits must be between 1 and 9.";
            return new Course(this);
        }
    }
}