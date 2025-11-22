package testingTutorial;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for java.util.Collections.unmodifiableList.

 * Contract:
 *   - Any attempt to modify an unmodifiable list (e.g. add, remove) must throw
 *     UnsupportedOperationException.
 *   - It must still be possible to read and iterate over the elements.
 */
public class TestUnmodifiableLists {

    @Test
    void unmodifiableList_addOperationThrowsException() {
        // Create a modifiable list first
        List<String> original = new ArrayList<>();
        original.add("a");
        original.add("b");

        // Wrap it in an unmodifiable view
        List<String> unmodifiable = Collections.unmodifiableList(original);

        // Attempting to modify the unmodifiable list should throw
        // UnsupportedOperationException according to the contract.
        assertThrows(
                UnsupportedOperationException.class,
                () -> unmodifiable.add("c"),
                "add() on an unmodifiable list must throw UnsupportedOperationException."
        );
    }

    @Test
    void unmodifiableList_canStillBeIterated() {
        List<String> original = new ArrayList<>();
        original.add("a");
        original.add("b");

        List<String> unmodifiable = Collections.unmodifiableList(original);

        // We should still be able to iterate over the unmodifiable list.
        StringBuilder sb = new StringBuilder();
        for (String s : unmodifiable) {
            sb.append(s);
        }

        assertEquals(
                "ab",
                sb.toString(),
                "Iteration over an unmodifiable list should still work and see the underlying elements."
        );
    }
}
