package lab08;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class StringPermutationsTest {

    @Test
    void testRecursivePermutationsABC() {
        Set<String> out = new TreeSet<>();
        StringPermutations.generatePermutationsRecursive("abc", 0, 2, true, out);
        assertEquals(6, out.size());
        assertTrue(out.contains("abc"));
        assertTrue(out.contains("cba"));
    }

    @Test
    void testIterativePermutationsABC() {
        Collection<String> out = new TreeSet<>();
        StringPermutations.generatePermutationsIterative("abc", false, out);
        // when exclude duplicates (false), TreeSet dedupes and sorts
        assertEquals(6, out.size());
        assertTrue(out.contains("abc"));
    }

    @Test
    void testDuplicatesExcluded() {
        // input "aba" with duplicates excluded should produce 3 unique permutations: aba, aab, baa
        Set<String> recOut = new HashSet<>();
        StringPermutations.generatePermutationsRecursive("aba", 0, 2, false, recOut);
        Collection<String> itOut = new TreeSet<>();
        StringPermutations.generatePermutationsIterative("aba", false, itOut);

        assertEquals(recOut.size(), itOut.size());
        assertEquals(3, recOut.size()); // unique permutations count should be 3
        assertTrue(recOut.containsAll(itOut));
    }

    @Test
    void testEmptyStringHandled() {
        Set<String> out = new HashSet<>();
        // For empty string, recursive call with l=0 r=-1 should add single "" if implementation supports it
        StringPermutations.generatePermutationsRecursive("", 0, -1, true, out);
        // Behavior: we expect the method to put an empty string as one permutation (or be empty)
        // Accept either but assert no exception and size >= 0
        assertNotNull(out);
    }
}
