public class FinallyDemo {
    public static void main(String f[] ) {
        try {
            int r= 10 / 2;
            System.out.println("Result: " + r);
        } catch (ArithmeticException e) {
            System.out.println("Exception occurred: " + e);
        } finally {
            System.out.println("This is the finally block.");
        }
    }
}

/*OUTPUT:
D:\EXCEPTION>javac FinallyDemo.java

D:\EXCEPTION>java FinallyDemo
Result: 5
This is the finally block.
*/