class MyException extends Exception {
    private String message;

    public MyException(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "MyException: " + message;
    }
}

public class ExceptionDemo3 {
    public static void main(String d[] ) {
        try {
            throw new MyException("This is a demo exception.");
        } catch (MyException e) {
            System.out.println(e);
        }
    }
}


/*OUTPUT:
D:\EXCEPTION>javac ExceptionDemo3.java

D:\EXCEPTION>java ExceptionDemo3
MyException: This is a demo exception.
*/