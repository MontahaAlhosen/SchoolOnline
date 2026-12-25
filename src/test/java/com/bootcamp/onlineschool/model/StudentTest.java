package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu", 20);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
        assertEquals(20, student.getAge());
    }
    
    @Test
    @DisplayName("Should validate email format and domain")
    public void testEmailValidation() {
        // Valid emails
        assertTrue(student.isValidEmail());

        Student validEmail = new Student(
                "STU002", "Jane Doe", "john.doe@school.edu", 20
        );
        assertTrue(validEmail.isValidEmail());

        // Invalid emails
        Student invalidFormat = new Student(
                "STU003", "Invalid", "invalid", 20
        );
        assertFalse(invalidFormat.isValidEmail());

        Student gmailEmail = new Student(
                "STU004", "Gmail User", "student@gmail.com", 20
        );
        assertFalse(gmailEmail.isValidEmail());

        Student schoolComEmail = new Student(
                "STU005", "School User", "student@school.com", 20
        );
        assertFalse(schoolComEmail.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
        assertTrue(result.contains("20"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu", 20);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu", 20);
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }

    @Test
    @DisplayName("Should accept valid ages")
    public void testValidAges() {
        student.setAge(16);
        assertEquals(16, student.getAge());

        student.setAge(50);
        assertEquals(50, student.getAge());

        student.setAge(100);
        assertEquals(100, student.getAge());
    }

    @Test
    @DisplayName("Should reject invalid ages")
    public void testInvalidAges() {
        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
    }

    @Test
    @DisplayName("Should update student age")
    public void testAgeSetterGetter() {
        student.setAge(25);
        assertEquals(25, student.getAge());
    }

    @Test
    @DisplayName("Should reject invalid age during student creation")
    public void testInvalidAgeInConstructor() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Student("STU002", "Jane Doe", "jane@school.edu", 15)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Student("STU003", "John Smith", "john@school.edu", 101)
        );
    }

    @Test
    @DisplayName("Should enroll in course and calculate total credits")
    public void testCourseEnrollmentAndCredits() {
        Course course1 = new Course("CS101", "Computer Science I", 3);
        Course course2 = new Course("MATH101", "Calculus I", 4);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        assertEquals(2, student.getEnrolledCourses().size());
        assertEquals(7, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should prevent duplicate course enrollment")
    public void testPreventDuplicateEnrollment() {
        Course course1 = new Course("CS101", "Computer Science I", 3);
        Course duplicate = new Course("CS101", "Computer Science I", 3);

        student.enrollInCourse(course1);
        student.enrollInCourse(duplicate);

        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(3, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should drop enrolled course and update credits")
    public void testDropCourse() {
        Course course1 = new Course("CS101", "Computer Science I", 3);
        Course course2 = new Course("MATH101", "Calculus I", 4);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        boolean dropped = student.dropCourse("CS101");
        assertTrue(dropped);
        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(4, student.getTotalCredits());

        // Drop non-existent course
        boolean notDropped = student.dropCourse("PHYS101");
        assertFalse(notDropped);
    }

    @Test
    @DisplayName("Should reject null course enrollment")
    public void testEnrollNullCourse() {
        assertThrows(IllegalArgumentException.class, () -> student.enrollInCourse(null));
    }

    @Test
    @DisplayName("Should return defensive copy of enrolled courses")
    public void testDefensiveCopyEnrolledCourses() {
        Course course1 = new Course("CS101", "Computer Science I", 3);
        student.enrollInCourse(course1);

        List<Course> courses = student.getEnrolledCourses();
        courses.clear();

        assertEquals(1, student.getEnrolledCourses().size());
    }

    @Test
    @DisplayName("Should calculate perfect GPA (all A's)")
    public void testCalculateGpaPerfect() {
        Course c1 = new Course("CS101", "CS", 3);
        Course c2 = new Course("MATH101", "Math", 4);

        Map<Course, String> grades = new HashMap<>();
        grades.put(c1, "A");
        grades.put(c2, "a"); // case-insensitive

        double gpa = student.calculateGpa(grades);
        assertEquals(4.0, gpa, 0.001);
        assertEquals(4.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should calculate mixed grades GPA")
    public void testCalculateGpaMixed() {
        Course c1 = new Course("CS101", "CS", 3); // A = 4.0 * 3 = 12
        Course c2 = new Course("MATH101", "Math", 3); // B = 3.0 * 3 = 9
        // Total points = 21, total credits = 6 -> GPA = 3.5

        Map<Course, String> grades = new HashMap<>();
        grades.put(c1, "A");
        grades.put(c2, "B");

        double gpa = student.calculateGpa(grades);
        assertEquals(3.5, gpa, 0.001);
        assertEquals(3.5, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should handle invalid grades gracefully")
    public void testCalculateGpaInvalidGrades() {
        Course c1 = new Course("CS101", "CS", 3); // A = 4.0 * 3 = 12
        Course c2 = new Course("MATH101", "Math", 3); // Invalid "X" ignored
        Course c3 = new Course("PHYS101", "Phys", 3); // null grade ignored
        // Valid total points = 12, total credits = 3 -> GPA = 4.0

        Map<Course, String> grades = new HashMap<>();
        grades.put(c1, "A");
        grades.put(c2, "X");
        grades.put(c3, null);
        grades.put(null, "B"); // null course ignored

        double gpa = student.calculateGpa(grades);
        assertEquals(4.0, gpa, 0.001);
        assertEquals(4.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should handle empty or null grade map")
    public void testCalculateGpaEmptyOrNullMap() {
        assertEquals(0.0, student.calculateGpa(new HashMap<>()), 0.001);
        assertEquals(0.0, student.calculateGpa(null), 0.001);
        assertEquals(0.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should calculate weighted GPA with different credit values")
    public void testCalculateGpaDifferentCredits() {
        Course c1 = new Course("CS101", "CS", 2); // A = 4.0 * 2 = 8
        Course c2 = new Course("MATH101", "Math", 4); // C = 2.0 * 4 = 8
        Course c3 = new Course("ENG101", "Eng", 3); // B = 3.0 * 3 = 9
        // Total points = 8 + 8 + 9 = 25, total credits = 2 + 4 + 3 = 9
        // GPA = 25 / 9 = 2.777...

        Map<Course, String> grades = new HashMap<>();
        grades.put(c1, "A");
        grades.put(c2, "C");
        grades.put(c3, "B");

        double gpa = student.calculateGpa(grades);
        assertEquals(25.0 / 9.0, gpa, 0.001);
    }
}
