/*Handle  System.out.println using class ArrayIndexOutofBoundsException*/

public class ArrayIndex1{
  
   public static void main(String a[]){
     try 
        {
           int arr[]= {1,3,5,7};   //[0].....[3]
           System.out.println(arr[10]);   //may throw exception
}
   //handling the array exception
catch(ArrayIndexOutOfBoundsException e)
{
          System.out.println(" "+e);
}
}
}

/*OUTPUT:

D:\EXCEPTION>javac ArrayIndex1.java

D:\EXCEPTION>java ArrayIndex1
 java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 4
*/