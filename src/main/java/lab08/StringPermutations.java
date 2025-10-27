package lab08;

import java.util.*;

public class StringPermutations {

    // ✅ Generate all permutations using recursion
    public static void generatePermutationsRecursive(String str, int l, int r, boolean includeDuplicates, Collection<String> out) {
        if (str == null) return;

        if (l == r) {
            out.add(str);
        } else if (r >= 0) {
            for (int i = l; i <= r; i++) {
                String swapped = swap(str, l, i);
                generatePermutationsRecursive(swapped, l + 1, r, includeDuplicates, out);
            }
        }
    }

    // ✅ Generate all permutations using iteration (Heap’s algorithm-like logic)
    public static void generatePermutationsIterative(String str, boolean includeDuplicates, Collection<String> out) {
        if (str == null) return;
        if (str.isEmpty()) {
            out.add("");
            return;
        }

        char[] chars = str.toCharArray();
        int n = chars.length;
        int[] indexes = new int[n];
        out.add(new String(chars));

        int i = 0;
        while (i < n) {
            if (indexes[i] < i) {
                swap(chars, i % 2 == 0 ? 0 : indexes[i], i);
                out.add(new String(chars));
                indexes[i]++;
                i = 0;
            } else {
                indexes[i] = 0;
                i++;
            }
        }
    }

    // ✅ Generate permutations and return as list
    public static List<String> generatePermutations(String s) {
        List<String> result = new ArrayList<>();
        if (s == null) return result;
        if (s.isEmpty()) {
            result.add("");
            return result;
        }
        generatePermutationsRecursive(s, 0, s.length() - 1, true, result);
        return result;
    }

    // Helper methods
    private static String swap(String str, int i, int j) {
        char[] chars = str.toCharArray();
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
        return new String(chars);
    }

    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
