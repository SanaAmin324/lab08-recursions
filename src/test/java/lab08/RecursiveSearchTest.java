package lab08;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecursiveSearchTest {

    @Test
    void testRecursiveSearch_found() {
        int[] arr = {2, 4, 6, 8, 10};
        assertTrue(RecursiveSearch.search(arr, 8, 0), "Should find 8 in array");
    }

    @Test
    void testRecursiveSearch_notFound() {
        int[] arr = {1, 3, 5};
        assertFalse(RecursiveSearch.search(arr, 2, 0), "Should not find 2 in array");
    }

    @Test
    void testRecursiveSearch_emptyArray() {
        int[] arr = {};
        assertFalse(RecursiveSearch.search(arr, 1, 0), "Should return false for empty array");
    }

    @Test
    void testIterativeSearch_found() {
        int[] arr = {10, 20, 30};
        assertTrue(RecursiveSearch.searchIterative(arr, 30));
    }

    @Test
    void testIterativeSearch_notFound() {
        int[] arr = {1, 2, 3};
        assertFalse(RecursiveSearch.searchIterative(arr, 5));
    }
}
