public class StringArrayTestDrive {
    public static void main(String[] args) {

        StringArray wrapper = new StringArray();

        wrapper.set(0, "A");
        test("A", wrapper.get(0));
        wrapper.set(1, null);
        test(null, wrapper.get(1));
        wrapper.set(2, "C");
        test("C", wrapper.get(2));

        test2 (2, wrapper.size());

    }

    private static void test(String expected, String actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected == null && actual == null || expected.equals(actual)) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }

    private static void test2(int expected, int actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (actual == expected) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }

}
//