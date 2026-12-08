public class StringArrayTestDrive {
    public static void main(String[] args) {

        StringArray wrapper = new StringArray();

        // test string
        wrapper.set(0, "A");
        test1("A", wrapper.get(0));

        //test null
        wrapper.set(1, null);
        test1(null, wrapper.get(1));

        //test zahl
        wrapper.set(2, "C");
        test1("C", wrapper.get(2));
        test2(2, wrapper.size());
    }
        //test string
    private static void test1(String expected, String actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected == null && actual == null || expected.equals(actual)) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }
        //test int
    private static void test2(int expected, int actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected == actual) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }
}

