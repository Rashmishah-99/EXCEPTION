import java.io.File;

public class RenameFile {
    public static void main(String[] args) {
        try {
            // Create second file
            File file = new File("second.txt");
            boolean isFileCreated = file.createNewFile();
            System.out.println("File Created: " + isFileCreated);

            // Rename file
            File renamedFile = new File("renamed_second.txt");
            boolean isRenamed = file.renameTo(renamedFile);
            System.out.println("File Renamed: " + isRenamed);
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
/*output:
D:\EXCEPTION>javac RenameFile.java

D:\EXCEPTION>java RenameFile
File Created: true
File Renamed: true
*/