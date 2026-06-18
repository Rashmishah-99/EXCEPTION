//NESTED TRY BLOCK

//MAIN TRY BLOCK

/*try  //outer try block
{
  statement 1;
  statement 2;
  //try catch block within another try block
  try
{*/
 
class NestedTryBlock{
   public static void main(String n[]){
//outer try block
try{
//inner try block 1                                  //try,catch,finally,throw,throws for 
try{                                                       //exception
System.out.println("going to divide by 0");                  
int b = 39/0;
}
 //catch block of inner try block 1
catch(ArithmeticException e)
{
   System.out.println(e);
}
//inner try block 2
try{
     int a[]=new int[5];
    //assigning the value out of array bounds
a[5]=4;
}
//catch block of inner try block 2
   catch(ArrayIndexOutOfBoundsException e)
{
     System.out.println(e);
}
}
//catch block of outer try block 
catch(Exception e)
{
     System.out.println("handled the exception outer catch");
}
   System.out.println("normal flow...");
}
}


/*OUTPUT:

D:\EXCEPTION>javac NestedTryBlock.java

D:\EXCEPTION>java NestedTryBlock
going to divide by 0
java.lang.ArithmeticException: / by zero
java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
normal flow...
*/