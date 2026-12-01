package FilehandlingPractice;
import java.io.*;
public class Question3 {

    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\akkus\\IdeaProjects\\HCLTech\\practice.txt");

        if (file.exists()) {
            System.out.println("File already exists: " + file.getAbsolutePath());
        } else {
            boolean created = file.createNewFile();
            if (created) {
                System.out.println("File created successfully: " + file.getAbsolutePath());
            } else {
                System.out.println("Failed to create the file.");
            }
        }
    }
}
