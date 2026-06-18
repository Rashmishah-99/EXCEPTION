import java.io.File;

public class DeleteFile {
    public static void main(String[] args) {
        try {
            // Create and rename file as in Q-2
            File file = new File("second.txt");
            file.createNewFile();
            File renamedFile = new File("renamed_second.txt");
            file.renameTo(renamedFile);

            // Delete renamed file
            boolean isDeleted = renamedFile.delete();
            System.out.println("File Deleted: " + isDeleted);
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

/*output:
D:\EXCEPTION>javac DeleteFile.java

D:\EXCEPTION>java DeleteFile
File Deleted: true
*/