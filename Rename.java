//Rename file name using renameTo() Function

import java.io.File;
import java.util.*;

 class Rename
{
   public static void main(String a[]){
       String s1,s2;
       File f1,f2;   //two file object
      Scanner sc=new Scanner(System.in);
      System.out.println("\n Enter old file name:");
      s1=sc.next();
      System.out.println("\n Enter new file name:");
      s2=sc.next();
      f1=new File(s1);
      f2=new File(s2);
     if(f1.renameTo(f2))
{

System.out.println("file rename");
}
 else
{
System.out.println("some error");
}
}
}

