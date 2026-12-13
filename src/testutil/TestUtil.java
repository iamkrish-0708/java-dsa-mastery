package testutil;

import java.util.Arrays;
import java.util.Objects;

public class TestUtil {
    private static int passed = 0;
    private static int failed = 0;

    public static void check(String name, int actual, int expected) {
        if (actual == expected) {
            passed++;
        } else {
            failed++;
            System.err.println("FAIL [" + name + "]: expected " + expected + ", got " + actual);
        }
    }

    public static void check(String name, int[] actual, int[] expected) {
        if (Arrays.equals(actual, expected)) {
            passed++;
        } else {
            failed++;
            System.err.println("FAIL [" + name + "]: expected " + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
    }

    public static void check(String name, Object actual, Object expected) {
        if (Objects.equals(actual, expected)) {
            passed++;
        } else {
            failed++;
            System.err.println("FAIL [" + name + "]: expected " + expected + ", got " + actual);
        }
    }

    public static void printSummaryAndExitIfFailed() {
        System.out.println("Checks finished: " + passed + " passed, " + failed + " failed.");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
