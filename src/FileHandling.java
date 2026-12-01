import java.io.*;
public class FileHandling {
    public static void main(String[] args) throws IOException {

        File file = new File("demo.txt");

        if (file.createNewFile()) {
            System.out.println("File created successfully");
        } else {
            System.out.println("File already exists");
        }

        System.out.println("File exists: " + file.exists());
        System.out.println("File name: " + file.getName());
        System.out.println("File path: " + file.getPath());
        System.out.println("Absolute path: " + file.getAbsolutePath());
        System.out.println("File size: " + file.length() + " bytes");

        FileWriter fw = new FileWriter("demo.txt");
        fw.write("Hello Good morning my name is Ayush");
        fw.append("Currently placed in HCLtech");
        fw.close();
    }

}
