//How to Create a File

import java.io.File;
import java.io.IOException;

public class F1
{
   public static void main(String a[]){

try
{
  File f=new File("D:\\RKU\\B.TECH_2023\\FILE\\File.txt");
     if(f.createNewFile())
{

System.out.println("file name is"+f.getName()+"is successfully created");
}
 else
{
System.out.println("File is already exists.");
}
}

catch(IOException e)
{
   System.out.println("unexcepted error");
}
}
}
/*OUTPUT:

D:\EXCEPTION>javac F1.java

D:\EXCEPTION>java F1
unexcepted error
*/