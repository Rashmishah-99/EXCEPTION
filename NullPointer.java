//NullPointerException: String s=null;

public class NullPointer
{
  public static void main(String s1[])
{
     try 
     {
     String s=null;
     System.out.println("len:"+s.length());   //may throw exception
}
     catch(NullPointerException e)
{
      System.out.println(e);
}
          
     finally
{
           System.out.println("always finally block execute");
}
}
}

/*OUTPUT:
D:\EXCEPTION>javac NullPointer.java

D:\EXCEPTION>java NullPointer
java.lang.NullPointerException: Cannot invoke "String.length()" because "<local1>" is null
always finally block execute
*/