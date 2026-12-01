package FilehandlingPractice;
import java.io.*;
public class Question2 {

    public static void main(String[] args) throws IOException {
        String filePath = "C:\\Users\\akkus\\IdeaProjects\\HCLTech\\practice.txt";
        FileWriter writer = new FileWriter(filePath);
        writer.write("Welcome to File Handling");
        writer.close();
        FileWriter appender = new FileWriter(filePath, true);
        appender.append(" Stored in another folder");
        appender.close();

    }
}
