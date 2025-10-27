package lab08;

/**
 * RecursiveSearch
 *
 * A simple recursive linear search algorithm implementation.
 *
 * Usage:
 *   gradle run --args="<mode> <target>"
 *
 * Example:
 *   gradle run --args="search 5"
 *
 * This class provides both iterative and recursive search methods,
 * but the recursive one is the focus for testing recursion.
 */
public class RecursiveSearch {

    /**
     * Recursively searches for a target value in an integer array.
     *
     * @param arr    Array of integers to search.
     * @param target Value to find.
     * @param index  Current index being examined.
     * @return true if target is found; false otherwise.
     */
    public static boolean search(int[] arr, int target, int index) {
        // Base case: end of array
        if (index >= arr.length) {
            return false;
        }
        // Found the element
        if (arr[index] == target) {
            return true;
        }
        // Recursive case: move to next index
        return search(arr, target, index + 1);
    }

    /**
     * Iterative search (for comparison)
     */
    public static boolean searchIterative(int[] arr, int target) {
        for (int n : arr) {
            if (n == target) return true;
        }
        return false;
    }

    /**
     * Main method for manual testing
     */
    public static void main(String[] args) {
        int[] data = {2, 4, 6, 8, 10, 12};
        int target = 8;

        System.out.println("Array: 2, 4, 6, 8, 10, 12");
        System.out.println("Searching for: " + target);

        boolean foundRec = search(data, target, 0);
        boolean foundIter = searchIterative(data, target);

        System.out.println("Recursive search result: " + foundRec);
        System.out.println("Iterative search result: " + foundIter);
    }
}
