//userdefine exception using throw keyword and constructor
class userthrow extends Exception
{
String a1;
//create constructor to pass message
userthrow(String a2)
{
a1=a2;
}
public String toString() //convert object to string message                                                          
{
return("User created exception:"+a1);
}
}
class throw1
{
public static void main(String args[])
{
try
{
//throw exception
throw new userthrow("user throw exception");

}
catch(userthrow u) //u object to string
{
System.out.println(u); //print message
}
}
}

/*OUTPUT: 

D:\EXCEPTION>javac throw1.java

D:\EXCEPTION>java throw1
User created exception:user throw exception
*/
