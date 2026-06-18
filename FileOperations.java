import java.io.File;

public class FileOperations {
    public static void main(String[] args) {
        try {
            // (i) Create a new file
            File file = new File("first.txt");
            boolean isFileCreated = file.createNewFile();
            System.out.println("File Created: " + isFileCreated);

            // (ii) Get file name
            System.out.println("File name is: " + file.getName());

            // (iii) Get absolute path
            System.out.println("File path is: " + file.getAbsolutePath());

            // (iv) Check if readable
            System.out.println("File read operation: " + file.canRead());

            // (v) Check if writable
            System.out.println("File write operation: " + file.canWrite());

            // (vi) Check if readable (repeated)
            System.out.println("File read operation (again): " + file.canRead());

            // (vii) File length
            System.out.println("File length in bytes: " + file.length());

            // (viii) Check if it is a file
            System.out.println("Is File: " + file.isFile());

            // (ix) Check if it is a directory
            System.out.println("Is Directory: " + file.isDirectory());

            // (x) Check if file exists
            System.out.println("Does file exist: " + file.exists());
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

/*OUTPUT:
D:\EXCEPTION>javac FileOperations.java

D:\EXCEPTION>java FileOperations
File Created: true
File name is: first.txt
File path is: D:\EXCEPTION\first.txt
File read operation: true
File write operation: true
File read operation (again): true
File length in bytes: 0
Is File: true
Is Directory: false
Does file exist: true
*/
