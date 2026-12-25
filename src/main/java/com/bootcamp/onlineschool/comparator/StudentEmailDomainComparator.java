package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;
import java.util.Locale;

/**
 * Comparator to sort students by email domain ascending (case-insensitive), then name ascending (case-insensitive)
 */
public class StudentEmailDomainComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == null && s2 == null) return 0;
        if (s1 == null) return -1;
        if (s2 == null) return 1;

        String domain1 = extractDomain(s1.getEmail());
        String domain2 = extractDomain(s2.getEmail());

        int domainCompare = domain1.compareToIgnoreCase(domain2);
        if (domainCompare != 0) {
            return domainCompare;
        }

        String name1 = s1.getName() != null ? s1.getName() : "";
        String name2 = s2.getName() != null ? s2.getName() : "";
        return name1.compareToIgnoreCase(name2);
    }

    private String extractDomain(String email) {
        if (email == null) {
            return "";
        }
        int atIndex = email.indexOf('@');
        if (atIndex >= 0 && atIndex < email.length() - 1) {
            return email.substring(atIndex + 1).toLowerCase(Locale.ROOT);
        }
        return email.toLowerCase(Locale.ROOT);
    }
}
