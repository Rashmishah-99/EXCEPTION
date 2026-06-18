import java.io.File;
import java.io.IOException;

class FileDemo {
    public static void main(String[] args) {
        try {
            // Specify the file path
            File f = new File("D:\\File1.txt");

            // Check if the file exists, and create if it doesn't
            boolean fileCreated = f.createNewFile(); // Create file if not already exists
            System.out.println("File Created: " + fileCreated);

            // Display file details
            System.out.println("File name is: " + f.getName());
            System.out.println("File path is: " + f.getAbsolutePath());
            System.out.println("File read operation: " + f.canRead());
            System.out.println("File write operation: " + f.canWrite());
            System.out.println("File length in bytes: " + f.length());
            System.out.println("is File: " + f.isFile());
            System.out.println("is directory: " + f.isDirectory());
            System.out.println("is exists: " + f.exists());
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
/*OUTPUT:
D:\EXCEPTION>javac FileDemo.java

D:\EXCEPTION>java FileDemo
File Created: true
File name is: File1.txt
File path is: D:\File1.txt
File read operation: true
File write operation: true
File length in bytes: 0
is File: true
is directory: false
is exists: true
*/