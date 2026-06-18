//Multiple Catch block
 
 class MultipleCatch
{
     public static void main(String s[]){
          try{
              int a[]=new int[5];     //[0]....[4]
              a[0]=20;
              a[1]=3;
              a[2]=4;
              a[3]=6;
              a[4]=8;
              a[5]=30/0;    //arithmetic exception
           }
catch(ArrayIndexOutOfBoundsException e2)
   {
          System.out.println("array index out of bounds exception"+e2);
}
catch(ArithmeticException e)
  { 
          System.out.println("Divide by zero"+e);
}
catch(Exception e1)
    {
          System.out.println("array index out of bounds exception"+e1);
}
}
}


/*D:\EXCEPTION>javac MultipleCatch.java

D:\EXCEPTION>java MultipleCatch
Divide by zerojava.lang.ArithmeticException: / by zero  
}
*/