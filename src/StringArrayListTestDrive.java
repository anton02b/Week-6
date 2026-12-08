
public class StringArrayListTestDrive {

    public static void main(String[] args) {



    }

    // Test String
    private static void test(String expected, String actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;

        if (expected == null && actual == null ||
                expected != null && expected.equals(actual)) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }

    // Test int
    private static void test(int expected, int actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;

        if (expected == actual) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }
}
