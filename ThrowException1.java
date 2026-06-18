//throw exception in class
class ThrowException1
{
public static void main(String[] args)
{
try
{
throw new NullPointerException();
}
catch(NullPointerException n)
{
System.out.println("null pointer exception occured: "+n);

}
finally
{
System.out.println("Finally excutes");
}
}
}

/*OUTPUT:

D:\EXCEPTION>javac ThrowException1.java

D:\EXCEPTION>java ThrowException1
null pointer exception occured: java.lang.NullPointerException
Finally excutes
*/