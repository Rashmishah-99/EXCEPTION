//Above code with try catch block
 import java.util.Scanner;
public class Exception2{
   public static void main(String a[]){
   try{
       //code that may raise exception
        int b;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter value of b:");
        sc.nextInt();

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

/*OUTPUT:*/
