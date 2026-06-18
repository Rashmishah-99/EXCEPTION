class MultiCatchEx2
{
   public static void main(String x[]){
      String s="Scientech Easy";
      int a[]= {0,1,2,3,4,5};  //[0]....[5]
      try
      {
       s=null;
       int sLength=s.length();
       System.out.println("String length:" +sLength);
 	int b=6;
       System.out.println(a[b]);
}
catch(NullPointerException npe)
{  
  System.out.println("Exception is caught");
}
catch(ArrayIndexOutOfBoundsException aie)
{
  System.out.println("Exception is caught"+aie);
  }
}
}
/*
OUTPUT:

D:\EXCEPTION>javac MultiCatchEx2.java

D:\EXCEPTION>java MultiCatchEx2
Exception is caught
*/