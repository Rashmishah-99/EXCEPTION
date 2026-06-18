/*Create array of numbers with size= 5.
try to access element of index 10 and find is there any exception occurs?
Write code to handle exception.*/
public class ArrayDemo {
    public static void main(String a[]) {
        // Create an array of size 5
        int[] array = {1, 2, 3, 4, 5};

        // Try to access the element at index 10
        try {
            int element = array[10];
            System.out.println("Element at index 10: " + element);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("IndexError: Unable to access index 10. " + e);
        }
    }
}


/*OUTPUT:
D:\EXCEPTION>javac ArrayDemo.java

D:\EXCEPTION>java ArrayDemo
IndexError: Unable to access index 10. java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 5
*/