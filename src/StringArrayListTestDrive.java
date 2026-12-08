
public class StringArrayListTestDrive {

    public static void main(String[] args) {

        // Test empty list
        StringArrayList wrapper = new StringArrayList();
        test(0, wrapper.size());

        // Test set on empty list
        wrapper.set(0, "A");
        test(0, wrapper.size());

        // Test add
        test(0, wrapper.add("A"));
        test(1, wrapper.add("B"));
        test(2, wrapper.add("C"));

        test(3, wrapper.size());
        test("A", wrapper.get(0));
        test("B", wrapper.get(1));
        test("C", wrapper.get(2));

        // Test remove
        wrapper.remove(1);

        test(2, wrapper.size());
        test("A", wrapper.get(0));
        test("C", wrapper.get(1));

        // Test add after remove
        test(2, wrapper.add("D"));
        test(3, wrapper.size());
        test("D", wrapper.get(2));

        // Test null
        test(-1, wrapper.add(null));
        test(3, wrapper.size());

        // Test invalid index
        test(null, wrapper.get(10));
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

