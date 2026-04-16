// User-defined methods demonstration
class MethodExamole {

    // Method without arguments and without return type
    void method1() {
        System.out.println("Method without arguments and without return type");
    }

    // Method with arguments and without return type
    void method2(int a) {
        System.out.println("Method with argument and without return type: " + a);
    }

    // Method with arguments and with return type
    int method3(int a, int b) {
        return a + b;
    }

    // Main method to call all user-defined methods
    public static void main(String[] args) {
        // Create an instance of the class
        MethodExamples obj = new MethodExamples();

        // Call method without arguments and without return type
        obj.method1();

        // Call method with arguments and without return type
        obj.method2(10);

        // Call method with arguments and with return type
        obj.method3(5, 7);
        System.out.println("Method with arguments and return type: " +obj.method3(5, 7));
    }
}