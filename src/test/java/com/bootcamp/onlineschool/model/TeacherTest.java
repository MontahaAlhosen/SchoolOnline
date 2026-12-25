package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher and Inheritance Tests")
public class TeacherTest {

    private Teacher teacher;
    private Student student;

    @BeforeEach
    public void setUp() {
        teacher = new Teacher("TCH001", "Dr. Smith", "smith@school.edu", "Computer Science");
        student = new Student("STU001", "Alice Johnson", "alice@school.edu", 20);
    }

    @Test
    @DisplayName("Should create teacher with valid data")
    public void testTeacherCreation() {
        assertNotNull(teacher);
        assertEquals("TCH001", teacher.getId());
        assertEquals("Dr. Smith", teacher.getName());
        assertEquals("smith@school.edu", teacher.getEmail());
        assertEquals("Computer Science", teacher.getDepartment());
        assertEquals("Teacher", teacher.getRole());
    }

    @Test
    @DisplayName("Should return correct roles for Student and Teacher")
    public void testGetRole() {
        assertEquals("Student", student.getRole());
        assertEquals("Teacher", teacher.getRole());
    }

    @Test
    @DisplayName("Should support polymorphism with User references")
    public void testPolymorphism() {
        User user1 = student;
        User user2 = teacher;

        assertEquals("Student", user1.getRole());
        assertEquals("Teacher", user2.getRole());
        assertEquals("STU001", user1.getId());
        assertEquals("TCH001", user2.getId());
    }

    @Test
    @DisplayName("Should assign and remove courses for teacher")
    public void testTeacherCoursesManagement() {
        Course course1 = new Course("CS101", "Intro to CS", 3);
        Course course2 = new Course("CS102", "Data Structures", 4);

        teacher.assignCourse(course1);
        teacher.assignCourse(course2);

        List<Course> taught = teacher.getCoursesTaught();
        assertEquals(2, taught.size());

        // Test duplicate assignment prevention
        teacher.assignCourse(course1);
        assertEquals(2, teacher.getCoursesTaught().size());

        // Test remove course
        boolean removed = teacher.removeCourse("CS101");
        assertTrue(removed);
        assertEquals(1, teacher.getCoursesTaught().size());

        // Test remove non-existent course
        boolean notRemoved = teacher.removeCourse("PHYS999");
        assertFalse(notRemoved);
    }

    @Test
    @DisplayName("Should reject null course assignment")
    public void testAssignNullCourse() {
        assertThrows(IllegalArgumentException.class, () -> teacher.assignCourse(null));
    }

    @Test
    @DisplayName("Should return defensive copy of courses taught")
    public void testDefensiveCopyCoursesTaught() {
        Course course1 = new Course("CS101", "Intro to CS", 3);
        teacher.assignCourse(course1);

        List<Course> courses = teacher.getCoursesTaught();
        courses.clear();

        assertEquals(1, teacher.getCoursesTaught().size());
    }

    @Test
    @DisplayName("Should enforce equals and hashCode based on ID and class type")
    public void testEqualsAndHashCode() {
        Teacher teacher2 = new Teacher("TCH001", "Different Name", "diff@school.edu", "Math");
        Teacher teacher3 = new Teacher("TCH002", "Dr. Smith", "smith@school.edu", "Computer Science");

        assertEquals(teacher, teacher2);
        assertEquals(teacher.hashCode(), teacher2.hashCode());
        assertNotEquals(teacher, teacher3);

        // Test that Student and Teacher with same ID are NOT equal (due to getClass())
        Student studentWithSameId = new Student("TCH001", "Dr. Smith", "smith@school.edu", 30);
        assertNotEquals(teacher, studentWithSameId);
    }

    @Test
    @DisplayName("Should generate correct toString representation for Teacher")
    public void testToString() {
        String result = teacher.toString();
        assertTrue(result.contains("TCH001"));
        assertTrue(result.contains("Dr. Smith"));
        assertTrue(result.contains("smith@school.edu"));
        assertTrue(result.contains("Computer Science"));
    }
}
