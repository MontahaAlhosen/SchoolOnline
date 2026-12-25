
package com.bootcamp.onlineschool.model;
import java.util.Locale;
import java.util.Objects;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

/**
 * Student class extending User, demonstrating:
 * - Inheritance from User
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private double gpa;
    private int age;
    private List<Course> enrolledCourses;

    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        super(studentId, name, email);
        this.gpa = 0.0;
        setAge(age);
        this.enrolledCourses = new ArrayList<>();
    }

    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        super(studentId, name, email);
        this.gpa = gpa;
        setAge(age);
        this.enrolledCourses = new ArrayList<>();
    }

    public String getStudentId() {
        return getId();
    }

    public void setStudentId(String studentId) {
        setId(studentId);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
    }
    /**
     * Enroll the student in a course
     */
    public void enrollInCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    /**
     * Drop a course by its ID
     */
    public boolean dropCourse(String courseId) {
        if (courseId == null) {
            return false;
        }
        return enrolledCourses.removeIf(c -> c.getCourseId().equals(courseId));
    }

    /**
     * Get a defensive copy of the enrolled courses list
     */
    public List<Course> getEnrolledCourses() {
        return new ArrayList<>(enrolledCourses);
    }

    /**
     * Calculate weighted GPA based on course grades map and update student's GPA field
     */
    public double calculateGpa(Map<Course, String> grades) {
        if (grades == null || grades.isEmpty()) {
            setGpa(0.0);
            return 0.0;
        }

        double totalGradePoints = 0.0;
        int totalCredits = 0;

        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();

            if (course == null || grade == null) {
                continue;
            }

            Double gradePoint = getGradePoint(grade.trim());
            if (gradePoint != null) {
                int credits = course.getCredits();
                totalGradePoints += gradePoint * credits;
                totalCredits += credits;
            }
        }

        if (totalCredits == 0) {
            setGpa(0.0);
            return 0.0;
        }

        double gpa = totalGradePoints / totalCredits;
        setGpa(gpa);
        return gpa;
    }

    private Double getGradePoint(String grade) {
        switch (grade.toUpperCase(Locale.ROOT)) {
            case "A":
                return 4.0;
            case "B":
                return 3.0;
            case "C":
                return 2.0;
            case "D":
                return 1.0;
            case "F":
                return 0.0;
            default:
                return null; // Invalid grade
        }
    }

    /**
     * Calculate total credits of all enrolled courses
     */
    public int getTotalCredits() {
        return enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    // Validate email format
    public boolean isValidEmail() {
        String email = getEmail();
        return email != null
                && email.contains("@")
                && email.contains(".")
                && email.toLowerCase(Locale.ROOT).endsWith("@school.edu");
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d}",
                getId(), getName(), getEmail(), gpa, age);
    }
}
