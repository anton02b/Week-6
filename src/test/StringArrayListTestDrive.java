package test;

import main.StringArrayList;

public class StringArrayListTestDrive {

    public static void main(String[] args) {

        // Test empty list
        System.out.println("empty List Test:");
        StringArrayList wrapper = new StringArrayList();
        test(0, wrapper.size());

        // Test set on empty list
        wrapper.set(0, "A");
        test(0, wrapper.size());

        // Test add
        System.out.println();
        System.out.println("add Test:");
        test(0, wrapper.add("A"));
        test(1, wrapper.add("B"));
        test(2, wrapper.add("C"));

        test(3, wrapper.size());
        test("A", wrapper.get(0));
        test("B", wrapper.get(1));
        test("C", wrapper.get(2));

        // Test remove
        System.out.println();
        System.out.println("remove Test");
        wrapper.remove(1);

        test(2, wrapper.size());
        test("A", wrapper.get(0));
        test("C", wrapper.get(1));

        // Test add after remove
        System.out.println();
        System.out.println("add after remove Test:");
        test(2, wrapper.add("D"));
        test(3, wrapper.size());
        test("D", wrapper.get(2));

        // Test null
        System.out.println();
        System.out.println("null Test:");
        test(-1, wrapper.add(null));
        test(3, wrapper.size());

        // Test invalid index
        System.out.println();
        System.out.println("invalid index Test:");
        test(null, wrapper.get(10));


        //New list for 3
        StringArrayList indexList = new StringArrayList();
        indexList.add("Lesen");
        indexList.add("Testen");
        indexList.add("Lesen");

        // Test indexOf
        System.out.println();
        System.out.println("indexOf Test:");
        test(0, indexList.indexOf("Lesen"));
        test(1, indexList.indexOf("Testen"));
        test(-1, indexList.indexOf("Abgeben"));

        // Remove first entry
        indexList.remove(0);

        // Test indexOf after remove
        System.out.println();
        System.out.println("indexOf after remove Test:");
        test(1, indexList.indexOf("Lesen"));



        // Test isEmpty
        System.out.println();
        System.out.println("isEmpty Test:");
        StringArrayList list2 = new StringArrayList();

        test(true, list2.isEmpty());

        list2.add("Lesen");
        list2.add("Testen");

        test(false, list2.isEmpty());

        // Test toArray
        System.out.println();
        System.out.println("toArray Test:");
        String[] array = list2.toArray();

        test(2, array.length);
        test("Lesen", array[0]);
        test("Testen", array[1]);

        // Test clear
        System.out.println();
        System.out.println("clear Test:");
        list2.clear();

        test(0, list2.size());
        test(true, list2.isEmpty());

        // Test add after clear
        System.out.println();
        System.out.println("add after clear Test:");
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

