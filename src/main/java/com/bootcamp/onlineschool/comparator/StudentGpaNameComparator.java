package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

/**
 * Comparator to sort students by GPA descending, then name ascending (case-insensitive)
 */
public class StudentGpaNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == null && s2 == null) return 0;
        if (s1 == null) return -1;
        if (s2 == null) return 1;

        int gpaCompare = Double.compare(s2.getGpa(), s1.getGpa()); // descending
        if (gpaCompare != 0) {
            return gpaCompare;
        }

        String name1 = s1.getName() != null ? s1.getName() : "";
        String name2 = s2.getName() != null ? s2.getName() : "";
        return name1.compareToIgnoreCase(name2);
    }
}
