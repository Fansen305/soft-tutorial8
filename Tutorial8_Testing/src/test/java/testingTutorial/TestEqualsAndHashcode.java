package testingTutorial;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the equals/hashCode contract of Lecturer and Student.
 *
 * NOTE:
 *  - The test for Lecturer is designed to FAIL with the buggy implementation
 *    provided in the tutorial. It expresses the contract:
 *      "If two objects are equal according to equals(), they MUST have the same hashCode()."
 *  - The test for Student is expected to PASS because Student correctly
 *    implements the equals/hashCode contract.
 */
public class TestEqualsAndHashcode {

    @Test
    void lecturerEqualsImpliesSameHashCode_butImplementationIsBroken() {
        /*
         * You MUST choose the constructor arguments according to the real
         * equals() and hashCode() implementations in Lecturer.java.
         *
         * Typical tutorial bug (just as an example):
         *   - equals() compares fewer fields (e.g. only id)
         *   - hashCode() uses more fields (e.g. id + name)
         *
         * In that case, you want:
         *   - lecturer1 and lecturer2 to be equal according to equals()
         *     (so all fields used in equals() are the same)
         *   - but to produce different hash codes because the extra fields
         *     used in hashCode() differ.
         */

        // TODO: Adjust these values to match the actual implementations
        //       of equals() and hashCode() in Lecturer.
        // Example if equals() compares ONLY id, but hashCode() uses id + name:
        Lecturer lecturer1 = new Lecturer(1, "Alice", "Smith");
        Lecturer lecturer2 = new Lecturer(1, "Alice", "Brown");
        // If your equals() compares more fields, make those fields the same
        // in both lecturer1 and lecturer2.

        // 1) This test MUST actually execute, so we use assertTrue instead of Assumptions.
        assertTrue(
                lecturer1.equals(lecturer2),
                "These two Lecturer objects are expected to be equal according to equals(). " +
                        "If this fails, adjust the constructor arguments to satisfy equals()."
        );

        // 2) Contract under test:
        //    If two objects are equal, they MUST have equal hashCode().
        //
        //    According to the tutorial, Lecturer BREAKS this contract,
        //    so with the correct choice of test data this assertion should FAIL,
        //    thus exposing the bug in Lecturer.
        assertEquals(
                lecturer1.hashCode(),
                lecturer2.hashCode(),
                "Equal Lecturer objects MUST have the same hashCode according to the contract."
        );
    }

    @Test
    void studentEqualsImpliesSameHashCode_shouldPass() {
        /*
         * For Student, the equals/hashCode contract is implemented correctly
         * (according to the tutorial specification).
         *
         * We create two logically equal Student instances and assert that:
         *   - equals() returns true
         *   - hashCode() returns the same value
         */

        // TODO: Make sure these arguments match the real Student constructor.
        // Example if Student has the same fields as Lecturer:
        Student student1 = new Student(1, "Charlie", "Lee");
        Student student2 = new Student(1, "Charlie", "Lee");

        // Precondition: they MUST be equal according to equals()
        assertTrue(
                student1.equals(student2),
                "These two Student objects must be equal according to equals(). " +
                        "If this fails, adjust the constructor arguments."
        );

        // For a correct implementation, equal Students MUST have the same hashCode.
        assertEquals(
                student1.hashCode(),
                student2.hashCode(),
                "Equal Student objects MUST have the same hashCode."
        );
    }
}
