//Create new File using if file is already exists?

import java.io.File;
import java.io.IOException;

  class F2
{
   public static void main(String a[]){

try
{
//File f= new File("LOCATION OF DIRECTORY");
  File f=new File("D:\\RKU\\B.TECH_2023\\FILE\\File.txt");
     if(f.exists())
{
 System.out.println("File created"+f.createNewFile());
System.out.println("File name is"+f.getName()); //first true
System.out.println("Path of file"+f.getAbsolutePath());//true

System.out.println("Read"+f.canRead());//true
System.out.println("write"+f.canWrite());//true
System.out.println("length"+f.length()+"bytes");    //0 bytes
System.out.println("is directory"+f.isDirectory());//FALSE
System.out.println("is file"+f.isFile());  //True
}
 else
{
System.out.println("File doesn't exist.");
}
}

catch(IOException i)
{
   System.out.println(i);
}
}
}
/*OUTPUT:
D:\EXCEPTION>javac F2.java

D:\EXCEPTION>java F2
File doesn't exist.
*/