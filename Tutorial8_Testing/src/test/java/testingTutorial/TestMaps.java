package testingTutorial;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests to show how IdentityHashMap behaves differently from HashMap
 * with respect to the Map contract (using equals() for keys).
 *
 * According to the general Map contract (like HashMap):
 *   - If k1.equals(k2) is true, then using k2 to look up a value stored under k1
 *     should succeed (k2 and k1 are considered the same key).
 *
 * IdentityHashMap violates this contract because it uses '==' instead of equals().
 */
public class TestMaps {

    @Test
    void identityHashMap_doesNotRespectEqualsBasedLookup_shouldFail() {
        // Create two different String objects that are equal() but not ==
        String k1 = new String("key");
        String k2 = new String("key");

        // Sanity checks: they must be different instances but equal in content
        assertNotSame(k1, k2, "k1 and k2 must be different instances.");
        assertEquals(k1, k2, "k1 and k2 must be equal according to equals().");

        Map<String, String> map = new IdentityHashMap<>();
        map.put(k1, "value");

        // For a "normal" Map implementation, we EXPECT this to work,
        // because k1.equals(k2) is true.
        //
        // This assertion is EXPECTED TO FAIL for IdentityHashMap, thereby
        // demonstrating that it violates the general Map contract.
        assertEquals(
                "value",
                map.get(k2),
                "For a general-purpose Map, looking up with an equal key should return the stored value."
        );
    }

    @Test
    void hashMap_respectsEqualsBasedLookup_shouldPass() {
        // Same setup: equal() but not == keys.
        String k1 = new String("key");
        String k2 = new String("key");

        assertNotSame(k1, k2, "k1 and k2 must be different instances.");
        assertEquals(k1, k2, "k1 and k2 must be equal according to equals().");

        Map<String, String> map = new HashMap<>();
        map.put(k1, "value");

        // HashMap uses equals() for key comparison, so this SHOULD succeed.
        assertEquals(
                "value",
                map.get(k2),
                "HashMap must allow lookup with an equal (but not identical) key."
        );
    }
}
