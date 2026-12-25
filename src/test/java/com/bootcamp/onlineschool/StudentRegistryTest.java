package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.comparator.StudentNameComparator;
import com.bootcamp.onlineschool.comparator.StudentGpaNameComparator;
import com.bootcamp.onlineschool.comparator.StudentEmailDomainComparator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for StudentRegistry class
 * Demonstrates:
 * - Testing collections
 * - Testing search and filter operations
 * - Testing sorting
 * - Testing edge cases
 */
@DisplayName("StudentRegistry Class Tests")
public class StudentRegistryTest {
    
    private StudentRegistry registry;
    private Student student1;
    private Student student2;
    private Student student3;
    
    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        student1 = new Student("STU001", "Alice Johnson", "alice@school.edu", 3.8, 20);
        student2 = new Student("STU002", "Bob Smith", "bob@school.edu", 3.5, 22);
        student3 = new Student("STU003", "Charlie Brown", "charlie@school.edu", 3.9, 21);
    }
    
    @Test
    @DisplayName("Should add students to registry")
    public void testAddStudent() {
        registry.addStudent(student1);
        assertEquals(1, registry.getStudentCount());
        
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
    }
    
    @Test
    @DisplayName("Should throw exception when adding null student")
    public void testAddNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(null));
    }
    
    @Test
    @DisplayName("Should throw exception when adding student with invalid email")
    public void testAddStudentWithInvalidEmail() {
        Student invalidStudent = new Student("STU004", "Invalid", "invalid-email", 20);
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));
    }
    
    @Test
    @DisplayName("Should find student by ID")
    public void testFindStudentById() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        
        Student found = registry.findStudentById("STU001");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());
        
        Student notFound = registry.findStudentById("STU999");
        assertNull(notFound);
    }
    
    @Test
    @DisplayName("Should find students by name")
    public void testFindStudentsByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> results = registry.findStudentsByName("Charlie");
        assertEquals(1, results.size());
        assertEquals("Charlie Brown", results.get(0).getName());
        
        List<Student> allResults = registry.findStudentsByName("a");
        assertEquals(2, allResults.size()); // Alice and Charlie
    }
    
    @Test
    @DisplayName("Should remove student from registry")
    public void testRemoveStudent() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        boolean removed = registry.removeStudent("STU001");
        assertTrue(removed);
        assertEquals(1, registry.getStudentCount());
        
        boolean notRemoved = registry.removeStudent("STU999");
        assertFalse(notRemoved);
    }
    
    @Test
    @DisplayName("Should sort students by name")
    public void testSortByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByName();
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
    }
    
    @Test
    @DisplayName("Should sort students by GPA descending")
    public void testSortByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByGpa();
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
    }
    
    @Test
    @DisplayName("Should filter students by GPA threshold")
    public void testGetStudentsWithHighGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> highGpa = registry.getStudentsWithHighGpa(3.7);
        assertEquals(2, highGpa.size());
        
        List<Student> veryHighGpa = registry.getStudentsWithHighGpa(3.9);
        assertEquals(1, veryHighGpa.size());
    }
    
    @Test
    @DisplayName("Should calculate average GPA")
    public void testGetAverageGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        double average = registry.getAverageGpa();
        assertEquals((3.8 + 3.5 + 3.9) / 3, average, 0.01);
    }
    
    @Test
    @DisplayName("Should return 0 average GPA for empty registry")
    public void testGetAverageGpaEmpty() {
        assertEquals(0.0, registry.getAverageGpa());
    }
    
    @Test
    @DisplayName("Should clear all students")
    public void testClear() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        registry.clear();
        assertEquals(0, registry.getStudentCount());
    }

    @Test
    @DisplayName("Should find student by exact email")
    public void testFindStudentByEmailExact() {
        registry.addStudent(student1);
        registry.addStudent(student2);

        Student found = registry.findStudentByEmail("alice@school.edu");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());
    }

    @Test
    @DisplayName("Should find student by email case-insensitively")
    public void testFindStudentByEmailCaseInsensitive() {
        registry.addStudent(student1);

        Student found = registry.findStudentByEmail("ALICE@school.edu");
        assertNotNull(found);
        assertEquals("STU001", found.getStudentId());
    }

    @Test
    @DisplayName("Should return null when student email not found")
    public void testFindStudentByEmailNotFound() {
        registry.addStudent(student1);

        Student found = registry.findStudentByEmail("nonexistent@school.edu");
        assertNull(found);
    }

    @Test
    @DisplayName("Should return null for null, empty, or whitespace email")
    public void testFindStudentByEmailEdgeCases() {
        registry.addStudent(student1);

        assertNull(registry.findStudentByEmail(null));
        assertNull(registry.findStudentByEmail(""));
        assertNull(registry.findStudentByEmail("   "));
    }

    @Test
    @DisplayName("Should find students within GPA range with inclusive boundaries")
    public void testFindStudentsByGpaRangeInclusive() {
        student1.setGpa(3.8);
        student2.setGpa(3.5);
        student3.setGpa(3.9);
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> results = registry.findStudentsByGpaRange(3.5, 3.8);
        assertEquals(2, results.size()); // Alice (3.8) and Bob (3.5)
    }

    @Test
    @DisplayName("Should return empty list when no students match GPA range")
    public void testFindStudentsByGpaRangeNoMatches() {
        student1.setGpa(3.8);
        registry.addStudent(student1);

        List<Student> results = registry.findStudentsByGpaRange(1.0, 2.0);
        assertTrue(results.isEmpty());
    }

    @Test
    @DisplayName("Should return all students when GPA range covers all")
    public void testFindStudentsByGpaRangeAllMatches() {
        student1.setGpa(3.0);
        student2.setGpa(3.5);
        registry.addStudent(student1);
        registry.addStudent(student2);

        List<Student> results = registry.findStudentsByGpaRange(0.0, 4.0);
        assertEquals(2, results.size());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when min GPA > max GPA")
    public void testFindStudentsByGpaRangeInvalidBounds() {
        assertThrows(IllegalArgumentException.class, () -> registry.findStudentsByGpaRange(4.0, 2.0));
    }

    @Test
    @DisplayName("Should find students by exact email domain")
    public void testFindStudentsByEmailDomainExact() {
        registry.addStudent(student1); // alice@school.edu
        registry.addStudent(student2); // bob@school.edu

        List<Student> results = registry.findStudentsByEmailDomain("school.edu");
        assertEquals(2, results.size());
    }

    @Test
    @DisplayName("Should find students by email domain case-insensitively")
    public void testFindStudentsByEmailDomainCaseInsensitive() {
        registry.addStudent(student1); // alice@school.edu

        List<Student> results = registry.findStudentsByEmailDomain("SCHOOL.EDU");
        assertEquals(1, results.size());
        assertEquals("Alice Johnson", results.get(0).getName());
    }

    @Test
    @DisplayName("Should prevent partial domain matching")
    public void testFindStudentsByEmailDomainStrictMatch() {
        registry.addStudent(student1); // alice@school.edu

        List<Student> results = registry.findStudentsByEmailDomain("cs.school.edu");
        assertTrue(results.isEmpty());
    }

    @Test
    @DisplayName("Should include alice@school.edu and reject bob@not-school.edu")
    public void testFindStudentsByEmailDomainWithInvalidEmailStudent() {
        registry.addStudent(student1); // alice@school.edu

        Student invalidStudent = new Student("STU002", "Bob", "bob@not-school.edu", 22);
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));

        List<Student> results = registry.findStudentsByEmailDomain("school.edu");
        assertEquals(1, results.size());
        assertEquals("Alice Johnson", results.get(0).getName());
        assertFalse(results.contains(invalidStudent));
    }

    @Test
    @DisplayName("Should return empty list for null, empty, or whitespace domain")
    public void testFindStudentsByEmailDomainEdgeCases() {
        registry.addStudent(student1);

        assertTrue(registry.findStudentsByEmailDomain(null).isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("").isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("   ").isEmpty());
    }

    @Test
    @DisplayName("Should return empty list for empty registry filters")
    public void testSearchFiltersEmptyRegistry() {
        assertTrue(registry.findStudentsByGpaRange(2.0, 4.0).isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("school.edu").isEmpty());
    }

    @Test
    @DisplayName("Should sort students by name case-insensitively using StudentNameComparator")
    public void testStudentNameComparator() {
        Student sA = new Student("STU001", "alice", "alice@school.edu", 20);
        Student sB = new Student("STU002", "Bob", "bob@school.edu", 20);
        Student sC = new Student("STU003", "charlie", "charlie@school.edu", 20);
        registry.addStudent(sB);
        registry.addStudent(sA);
        registry.addStudent(sC);

        List<Student> sorted = registry.getAllStudentsSorted(new StudentNameComparator());
        assertEquals("alice", sorted.get(0).getName());
        assertEquals("Bob", sorted.get(1).getName());
        assertEquals("charlie", sorted.get(2).getName());
    }

    @Test
    @DisplayName("Should sort students by GPA descending then name using StudentGpaNameComparator")
    public void testStudentGpaNameComparator() {
        Student s1 = new Student("STU001", "Zack", "zack@school.edu", 3.5, 20);
        Student s2 = new Student("STU002", "Adam", "adam@school.edu", 3.8, 20);
        Student s3 = new Student("STU003", "Bob", "bob@school.edu", 3.5, 20);
        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);

        List<Student> sorted = registry.getAllStudentsSorted(new StudentGpaNameComparator());
        assertEquals("Adam", sorted.get(0).getName());
        assertEquals("Bob", sorted.get(1).getName());
        assertEquals("Zack", sorted.get(2).getName());
    }

    @Test
    @DisplayName("Should sort students by email domain then name using StudentEmailDomainComparator")
    public void testStudentEmailDomainComparator() {
        Student s1 = new Student("STU001", "Zack", "zack@alpha.edu", 3.5, 20);
        Student s2 = new Student("STU002", "Adam", "adam@beta.edu", 3.8, 20);
        Student s3 = new Student("STU003", "Bob", "bob@alpha.edu", 3.5, 20);

        StudentEmailDomainComparator comparator = new StudentEmailDomainComparator();
        assertTrue(comparator.compare(s1, s3) > 0); // alpha.edu == alpha.edu, Zack > Bob
        assertTrue(comparator.compare(s1, s2) < 0); // alpha.edu < beta.edu

        registry.addStudent(student1); // john@school.edu
        Student studentZ = new Student("STU002", "Zack", "zack@school.edu", 3.5, 20);
        registry.addStudent(studentZ);

        List<Student> sorted = registry.getAllStudentsSorted(comparator);
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Zack", sorted.get(1).getName());
    }

    @Test
    @DisplayName("Should handle empty and single-element lists with custom comparators")
    public void testComparatorsEdgeCases() {
        assertTrue(registry.getAllStudentsSorted(new StudentNameComparator()).isEmpty());

        registry.addStudent(student1);
        List<Student> single = registry.getAllStudentsSorted(new StudentNameComparator());
        assertEquals(1, single.size());
        assertEquals(student1, single.get(0));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when comparator is null")
    public void testNullComparator() {
        registry.addStudent(student1);
        assertThrows(IllegalArgumentException.class, () -> registry.getAllStudentsSorted(null));
    }

    @Test
    @DisplayName("Should not modify original registry list order when sorting")
    public void testPreserveOriginalListOrder() {
        registry.addStudent(student2); // Bob (STU002)
        registry.addStudent(student1); // Alice (STU001)

        List<String> originalOrderIds = registry.findStudentsByName("").stream()
                .map(Student::getStudentId)
                .collect(Collectors.toList());

        List<Student> sorted = registry.getAllStudentsSorted(new StudentNameComparator());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());

        List<String> currentOrderIds = registry.findStudentsByName("").stream()
                .map(Student::getStudentId)
                .collect(Collectors.toList());

        assertEquals(originalOrderIds, currentOrderIds);
        assertEquals("STU002", currentOrderIds.get(0)); // Bob was added first
        assertEquals("STU001", currentOrderIds.get(1)); // Alice was added second
    }

    @Test
    @DisplayName("Should return correct GPA distribution including empty categories and boundaries")
    public void testGpaDistribution() {
        Student s1 = new Student("S1", "One", "one@school.edu", 4.0, 20); // A
        Student s2 = new Student("S2", "Two", "two@school.edu", 3.7, 20); // A
        Student s3 = new Student("S3", "Three", "three@school.edu", 3.69, 20); // B
        Student s4 = new Student("S4", "Four", "four@school.edu", 2.7, 20); // B
        Student s5 = new Student("S5", "Five", "five@school.edu", 2.69, 20); // C
        Student s6 = new Student("S6", "Six", "six@school.edu", 1.7, 20); // C
        Student s7 = new Student("S7", "Seven", "seven@school.edu", 1.69, 20); // D
        Student s8 = new Student("S8", "Eight", "eight@school.edu", 1.0, 20); // D
        Student s9 = new Student("S9", "Nine", "nine@school.edu", 0.99, 20); // F
        Student s10 = new Student("S10", "Ten", "ten@school.edu", 0.0, 20); // F

        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);
        registry.addStudent(s4);
        registry.addStudent(s5);
        registry.addStudent(s6);
        registry.addStudent(s7);
        registry.addStudent(s8);
        registry.addStudent(s9);
        registry.addStudent(s10);

        Map<String, Integer> dist = registry.getGpaDistribution();
        assertNotNull(dist);
        assertTrue(dist.containsKey("A"));
        assertTrue(dist.containsKey("B"));
        assertTrue(dist.containsKey("C"));
        assertTrue(dist.containsKey("D"));
        assertTrue(dist.containsKey("F"));

        assertEquals(2, dist.get("A"));
        assertEquals(2, dist.get("B"));
        assertEquals(2, dist.get("C"));
        assertEquals(2, dist.get("D"));
        assertEquals(2, dist.get("F"));
    }

    @Test
    @DisplayName("Should return correct top N students with tie-breaking and edge cases")
    public void testGetTopStudents() {
        Student s1 = new Student("S1", "Zack", "zack@school.edu", 3.5, 20);
        Student s2 = new Student("S2", "Adam", "adam@school.edu", 3.9, 20);
        Student s3 = new Student("S3", "Bob", "bob@school.edu", 3.5, 20); // Tie with Zack at 3.5 (Bob before Zack)

        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);

        // Top 2
        List<Student> top2 = registry.getTopStudents(2);
        assertEquals(2, top2.size());
        assertEquals("Adam", top2.get(0).getName()); // 3.9
        assertEquals("Bob", top2.get(1).getName()); // 3.5 (tie-breaker: Bob before Zack)

        // N > total students
        List<Student> top10 = registry.getTopStudents(10);
        assertEquals(3, top10.size());

        // N = 0 or negative
        assertTrue(registry.getTopStudents(0).isEmpty());
        assertTrue(registry.getTopStudents(-1).isEmpty());

        // Empty registry
        StudentRegistry emptyReg = new StudentRegistry();
        assertTrue(emptyReg.getTopStudents(2).isEmpty());
    }

    @Test
    @DisplayName("Should calculate students by GPA percentile with nearest-rank method")
    public void testGetStudentsByGpaPercentile() {
        Student s1 = new Student("S1", "One", "one@school.edu", 1.0, 20);
        Student s2 = new Student("S2", "Two", "two@school.edu", 2.0, 20);
        Student s3 = new Student("S3", "Three", "three@school.edu", 3.0, 20);
        Student s4 = new Student("S4", "Four", "four@school.edu", 4.0, 20);

        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);
        registry.addStudent(s4);

        // Percentile = 0 -> all students
        List<Student> p0 = registry.getStudentsByGpaPercentile(0.0);
        assertEquals(4, p0.size());

        // Percentile = 50 -> index = ceil(0.5 * 4) - 1 = 1 (GPA 2.0), returns GPAs >= 2.0 (2.0, 3.0, 4.0)
        List<Student> p50 = registry.getStudentsByGpaPercentile(50.0);
        assertEquals(3, p50.size());
        assertEquals(2.0, p50.get(0).getGpa());
        assertEquals(3.0, p50.get(1).getGpa());
        assertEquals(4.0, p50.get(2).getGpa());

        // Percentile = 100 -> highest GPA (4.0)
        List<Student> p100 = registry.getStudentsByGpaPercentile(100.0);
        assertEquals(1, p100.size());
        assertEquals(4.0, p100.get(0).getGpa());

        // Invalid percentiles
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(-0.1));
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(100.1));

        // Empty registry
        StudentRegistry emptyReg = new StudentRegistry();
        assertTrue(emptyReg.getStudentsByGpaPercentile(50.0).isEmpty());

        // Single student registry
        StudentRegistry singleReg = new StudentRegistry();
        singleReg.addStudent(s1);
        List<Student> singleP = singleReg.getStudentsByGpaPercentile(50.0);
        assertEquals(1, singleP.size());
    }

    @Test
    @DisplayName("Should include all students with GPA equal to or greater than cutoff GPA when ties exist at cutoff")
    public void testGetStudentsByGpaPercentileWithTiesAtCutoff() {
        Student s1 = new Student("S1", "One", "one@school.edu", 2.0, 20);
        Student s2 = new Student("S2", "Two", "two@school.edu", 3.0, 20);
        Student s3 = new Student("S3", "Three", "three@school.edu", 3.0, 20); // Tie at 3.0
        Student s4 = new Student("S4", "Four", "four@school.edu", 4.0, 20);

        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);
        registry.addStudent(s4);

        List<Student> results = registry.getStudentsByGpaPercentile(50.0);
        assertEquals(3, results.size());
        assertTrue(results.stream().allMatch(s -> s.getGpa() >= 3.0));
    }
}
