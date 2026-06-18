public class ExceptionDemo2 {  
    public static void main(String args[]) {  
        try {
            int number = 50 / 0;  
            System.out.println("number = " + number);  
        } catch (ArithmeticException e) {
            System.out.println("Exception occurred: " + e);
        }
    }  
}

/* OUTPUT:
D:\EXCEPTION>javac ExceptionDemo2.java

D:\EXCEPTION>java ExceptionDemo2
Exception occurred: java.lang.ArithmeticException: / by zero
*/