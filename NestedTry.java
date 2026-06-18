public class NestedTry {
    public static void main(String args[]) {
        try {
            int b = 30 / 0; // This causes ArithmeticException
            System.out.println("going to divide by 0");
            try {
                int[] a = new int[5];
                a[5] = 10; // This causes ArrayIndexOutOfBoundsException
                System.out.println(a[5]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Array Exception: " + e);
            } finally {
                System.out.println("Inner finally block executed.");
            }
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: " + e);
        } finally {
            System.out.println("Outer finally block executed.");
        }
    }
}

/*OUTPUT:
D:\EXCEPTION>javac NestedTry.java

D:\EXCEPTION>java NestedTry
Arithmetic Exception: java.lang.ArithmeticException: / by zero
Outer finally block executed.
*/