package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Teacher class extending User, representing a teacher in the online school system.
 */
public class Teacher extends User {
    private String department;
    private List<Course> coursesTaught;

    /**
     * Constructor for Teacher
     */
    public Teacher(String id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
        this.coursesTaught = new ArrayList<>();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    /**
     * Assign a course to the teacher
     */
    public void assignCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!coursesTaught.contains(course)) {
            coursesTaught.add(course);
        }
    }

    /**
     * Remove a course by course ID
     */
    public boolean removeCourse(String courseId) {
        if (courseId == null) {
            return false;
        }
        return coursesTaught.removeIf(c -> c.getCourseId().equals(courseId));
    }

    /**
     * Get a defensive copy of courses taught
     */
    public List<Course> getCoursesTaught() {
        return new ArrayList<>(coursesTaught);
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "Teacher{id='%s', name='%s', email='%s', department='%s'}",
                getId(), getName(), getEmail(), department);
    }
}
