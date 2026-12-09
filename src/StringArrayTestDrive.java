public class StringArrayTestDrive {
    public static void main(String[] args) {

        StringArray wrapper = new StringArray();
        StringArray wrapper2 = new StringArray();

        // test string
        System.out.println("string Test:");
        wrapper.set(0, "A");
        test("A", wrapper.get(0));

        //test null
        System.out.println();
        System.out.println("null Test:");
        wrapper.set(1, null);
        test(null, wrapper.get(1));

        //test size
        System.out.println();
        System.out.println("size Test:");
        wrapper.set(2, "C");
        test("C", wrapper.get(2));
        test(2, wrapper.size());

        //test remove
        System.out.println();
        System.out.println("remove Test:");
        wrapper.remove(0);
        test(null, wrapper.get(0));
        test(1, wrapper.size());

        //test add
        System.out.println();
        System.out.println("add Test:");

        //First 10 Songs
        for (int i = 0; i < 10; i++) {
            test(i, wrapper2.add("Song " + i));
        }

        //Add 11
        test(10, wrapper2.add("Song 10"));

        // Controls
        test(11, wrapper2.size());
        test("Song 0", wrapper2.get(0));
        test("Song 9", wrapper2.get(9));
        test("Song 10", wrapper2.get(10));



        //Print wrapper2
        System.out.println();
        System.out.println("Wrapper Print:");
        for (int i = 0; i < wrapper2.size(); i++) {
            System.out.println(wrapper2.get(i));
        }
    }

    //Method Overloading: Compiler wählt selbst die passende Methode

    //test string
    private static void test(String expected, String actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected == null && actual == null || expected.equals(actual)) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }
    //test int
    private static void test(int expected, int actual) {
        String result = "Expected: " + expected + " - Actual: " + actual;
        if (expected == actual) {
            System.out.println("OK " + result);
        } else {
            System.out.println("<> " + result);
        }
    }
}
