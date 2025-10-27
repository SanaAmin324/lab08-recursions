package lab08;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class FileSearchTest {

    @TempDir
    Path tempDir;

    @Test
    void testSingleFileFound() throws IOException {
        Files.createFile(tempDir.resolve("test.txt"));
        Map<String, List<String>> found = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        found.put("test.txt", new ArrayList<>());
        counts.put("test.txt", 0);

        FileSearch.searchRecursive(tempDir.toFile(),
                Collections.singletonList("test.txt"),
                false,
                found, counts);

        assertEquals(1, counts.get("test.txt"));
        assertFalse(found.get("test.txt").isEmpty());
    }

    @Test
    void testFileNotFound() {
        Map<String, List<String>> found = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        found.put("nope.txt", new ArrayList<>());
        counts.put("nope.txt", 0);

        FileSearch.searchRecursive(tempDir.toFile(),
                Collections.singletonList("nope.txt"),
                false,
                found, counts);

        assertEquals(0, counts.get("nope.txt"));
        assertTrue(found.get("nope.txt").isEmpty());
    }

    @Test
    void testMultipleFilesAndCounts() throws IOException {
        // create files in root and nested folder
        Files.createDirectories(tempDir.resolve("a/b"));
        Files.createFile(tempDir.resolve("a").resolve("note.txt"));
        Files.createFile(tempDir.resolve("a").resolve("b").resolve("note.txt"));
        Files.createFile(tempDir.resolve("readme.md"));

        List<String> targets = Arrays.asList("note.txt", "readme.md");
        Map<String, List<String>> found = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (String t : targets) {
            found.put(t, new ArrayList<>());
            counts.put(t, 0);
        }

        FileSearch.searchRecursive(tempDir.toFile(), targets, false, found, counts);

        assertEquals(2, counts.get("note.txt"));
        assertEquals(1, counts.get("readme.md"));
        assertEquals(2, found.get("note.txt").size());
    }

    @Test
    void testIgnoreCaseFlag() throws IOException {
        Files.createFile(tempDir.resolve("MyFile.TXT"));

        Map<String, List<String>> found = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        found.put("myfile.txt", new ArrayList<>());
        counts.put("myfile.txt", 0);

        // case-insensitive search should find MyFile.TXT when ignoreCase=true
        FileSearch.searchRecursive(tempDir.toFile(),
                Collections.singletonList("myfile.txt"),
                true,
                found, counts);

        assertEquals(1, counts.get("myfile.txt"));
    }

    @Test
    void testInvalidDirectoryHandledGracefully() {
        // calling searchRecursive on a non-directory should simply return (no exception)
        Path invalid = tempDir.resolve("does-not-exist");
        Map<String, List<String>> found = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        found.put("x.txt", new ArrayList<>());
        counts.put("x.txt", 0);

        // should not throw
        assertDoesNotThrow(() -> FileSearch.searchRecursive(invalid.toFile(),
                Collections.singletonList("x.txt"),
                false,
                found, counts));
    }
}
