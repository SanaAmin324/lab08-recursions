package lab08;

import java.io.File;
import java.util.*;

/**
 * Recursive File Search Program
 * Usage:
 *   java lab08.FileSearch <directory> <file1,file2,...> [--ignore-case|-i]
 */
public class FileSearch {

    public static void main(String[] args) {
        try {
            CommandLineOptions opts = CommandLineOptions.parse(args);
            runSearch(opts);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage: java lab08.FileSearch <directory> <file1,file2,...> [--ignore-case|-i]");
    }

    private static void runSearch(CommandLineOptions opts) {
        File dir = new File(opts.directory);
        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("Directory not found: " + opts.directory);
            return;
        }

        Map<String, List<String>> foundPaths = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();

        for (String f : opts.targets) {
            foundPaths.put(f, new ArrayList<>());
            counts.put(f, 0);
        }

        searchRecursive(dir, opts.targets, opts.ignoreCase, foundPaths, counts);

        for (String target : opts.targets) {
            int count = counts.get(target);
            if (count == 0) {
                System.out.println("File not found: " + target);
            } else {
                System.out.printf("Found %d occurrence(s) of \"%s\":%n", count, target);
                for (String path : foundPaths.get(target)) {
                    System.out.println("  " + path);
                }
            }
        }
    }

    /** Recursive Function */
    public static void searchRecursive(File dir, List<String> targets, boolean ignoreCase,
                                       Map<String, List<String>> foundPaths, Map<String, Integer> counts) {
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File f : files) {
            if (f.isFile()) {
                for (String target : targets) {
                    boolean match = ignoreCase ? f.getName().equalsIgnoreCase(target)
                                               : f.getName().equals(target);
                    if (match) {
                        foundPaths.get(target).add(f.getAbsolutePath());
                        counts.put(target, counts.get(target) + 1);
                    }
                }
            } else if (f.isDirectory()) {
                searchRecursive(f, targets, ignoreCase, foundPaths, counts);
            }
        }
    }

    // Helper for command line arguments
    static class CommandLineOptions {
        String directory;
        List<String> targets;
        boolean ignoreCase;

        static CommandLineOptions parse(String[] args) {
            if (args.length < 2) throw new IllegalArgumentException("Not enough arguments");
            CommandLineOptions opt = new CommandLineOptions();
            opt.directory = args[0];
            opt.targets = Arrays.asList(args[1].split(","));
            opt.ignoreCase = args.length > 2 && (args[2].equals("-i") || args[2].equals("--ignore-case"));
            return opt;
        }
    }
}
