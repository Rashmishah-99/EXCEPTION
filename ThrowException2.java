//throw and throws exception in Method
class ThrowException2
{
static void demo()throws ArithmeticException
{
throw new ArithmeticException("demo of throws");
}
public static void main(String args[])
{
try
{
demo();
}
catch (ArithmeticException E)
{
System.out.println("Exception Caught");
System.out.println(E.getMessage());
}
}
}

/*OUTPUT:
D:\EXCEPTION>javac ThrowException2.java

D:\EXCEPTION>java ThrowException2
Exception Caught
demo of throws
*/