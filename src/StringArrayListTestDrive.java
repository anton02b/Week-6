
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


        //New list for 3
        StringArrayList indexList = new StringArrayList();
        indexList.add("Lesen");
        indexList.add("Testen");
        indexList.add("Lesen");

        // Test indexOf
        test(0, indexList.indexOf("Lesen"));
        test(1, indexList.indexOf("Testen"));
        test(-1, indexList.indexOf("Abgeben"));

        // Remove first entry
        indexList.remove(0);

        // Test indexOf after remove
        test(1, indexList.indexOf("Lesen"));



        // Test isEmpty
        StringArrayList list2 = new StringArrayList();

        test(true, list2.isEmpty());

        list2.add("Lesen");
        list2.add("Testen");

        test(false, list2.isEmpty());

        // Test toArray
        String[] array = list2.toArray();

        test(2, array.length);
        test("Lesen", array[0]);
        test("Testen", array[1]);

        // Test clear
        list2.clear();

        test(0, list2.size());
        test(true, list2.isEmpty());

        // Test add after clear
        test(0, list2.add("Abgeben"));
        test("Abgeben", list2.get(0));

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

    // Test boolean
    private static void test(boolean expected, boolean actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;

        if (expected == actual) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }
}

