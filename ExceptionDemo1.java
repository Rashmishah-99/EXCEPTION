/*Find type of exception occurs in given code.

Rewrite code that handle Exception using try and catch block.

public class ExceptionDemo1
{  
    public static void main(String args[])
    {  
        int number=50/0;  
        System.out.println("number=" + number);  
    }  
  }*/

public class ExceptionDemo1  
{  
    public static void main(String s[])  
    {  
        try {  
            int number = 50 / 0;  
            System.out.println("number=" + number);  
        } catch (ArithmeticException e) {  
            System.out.println("An arithmetic error occurred: " + e.getMessage());  
        }  
    }  
}

/*OUTPUT:
D:\EXCEPTION>javac ExceptionDemo1.java

D:\EXCEPTION>java ExceptionDemo1
An arithmetic error occurred: / by zero
*/