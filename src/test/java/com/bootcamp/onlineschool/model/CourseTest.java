package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Course class
 */
@DisplayName("Course Class Tests")
public class CourseTest {

    private Course course;

    @BeforeEach
    public void setUp() {
        course = new Course("CS101", "Introduction to Computer Science", 3);
    }

    @Test
    @DisplayName("Should create course with valid data")
    public void testCourseCreation() {
        assertNotNull(course);
        assertEquals("CS101", course.getCourseId());
        assertEquals("Introduction to Computer Science", course.getName());
        assertEquals(3, course.getCredits());
    }

    @Test
    @DisplayName("Should set and get course fields correctly")
    public void testSettersGetters() {
        course.setCourseId("MATH101");
        assertEquals("MATH101", course.getCourseId());

        course.setName("Calculus I");
        assertEquals("Calculus I", course.getName());

        course.setCredits(4);
        assertEquals(4, course.getCredits());
    }

    @Test
    @DisplayName("Should compare courses by courseId in equals and hashCode")
    public void testEqualsAndHashCode() {
        Course course2 = new Course("CS101", "Different Name", 4);
        Course course3 = new Course("MATH101", "Math", 3);

        assertEquals(course, course2);
        assertEquals(course.hashCode(), course2.hashCode());
        assertNotEquals(course, course3);
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        String result = course.toString();
        assertTrue(result.contains("CS101"));
        assertTrue(result.contains("Introduction to Computer Science"));
        assertTrue(result.contains("3"));
    }
}
