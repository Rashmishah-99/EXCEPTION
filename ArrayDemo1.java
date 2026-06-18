public class ArrayDemo1 {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        try {
            System.out.println(numbers[10]); // Attempt to access index 10
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception occurred: " + e);
        }
    }
}

/*OUTPUT:
D:\EXCEPTION>javac ArrayDemo1.java

D:\EXCEPTION>java ArrayDemo1
Exception occurred: java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 5
*/