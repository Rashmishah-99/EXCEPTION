//Delete file using Delete() Function

import java.io.File;
import java.util.*;

 class Delete
{
   public static void main(String a[]){
       String s1;
       File f1;   
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the file name that you want delete:");
      s1=sc.next();
      f1=new File(s1);
      if(f1.exists())
{
      
     if(f1.delete())
{

System.out.println("file deleted successfully");
}
 else
{
System.out.println("some error occurrs");
}
}
}

