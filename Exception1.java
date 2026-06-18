//Above code with try catch block
 
public class Exception1{
   public static void main(String a[]){
   try{
       //code that may raise exception
        int c=100/0;
  //Take input user for a,b variable then check exception generate
}
 catch(ArithmeticException e)
{
    System.out.println("divide by zero:"+e);
}
  finally{
               System.out.println("always executed");
}
}
}

/*OUTPUT:
D:\EXCEPTION>javac Exception1.java

D:\EXCEPTION>java Exception1
divide by zero:java.lang.ArithmeticException: / by zero
always executed
*/