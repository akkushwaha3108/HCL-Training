package FilehandlingPractice;
import java.io.*;
public class Question1 {
        public static void main(String[] args) {
            File file = new File("practice.txt");

            System.out.println("File Name: " + file.getName());
            System.out.println("Path: " + file.getPath());
            System.out.println("Absolute Path: " + file.getAbsolutePath());
        }
    }
