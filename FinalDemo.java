public class FinalDemo {
    // final variable
    final int a = 10;

    // final method
    public final void display() {
        System.out.println("This is a final method.");
    }

    public static void main(String f[]) {
        FinalDemo f1 = new FinalDemo();
        System.out.println("Final Variable: " + f1.a);
        f1.display();
    }
}

// final class
final class FinalClass {
    // This class cannot be extended
}


/*OUTPUT:
D:\EXCEPTION>javac  FinalDemo.java

D:\EXCEPTION>java  FinalDemo
Final Variable: 10
This is a final method.
*/