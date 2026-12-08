package aufgabe1;

public class StringArrayTestDrive {
    public static void main(String[] args) {

        StringArray wrapper = new StringArray();

        wrapper.set(0, "A");
        test("A", wrapper.get(0));
    }

    private static void test(String expected, String actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected.equals(actual)) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }
}
