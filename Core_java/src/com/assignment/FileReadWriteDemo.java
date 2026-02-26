package com.assignment;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReadWriteDemo {
 public static void main(String[] args) {

     try {

         FileWriter fw = new FileWriter("demo.txt");
         fw.write("Welcome to Java File Handling.");
         fw.close();
         System.out.println("Data written successfully.");


         FileReader fr = new FileReader("demo.txt");
         int i;
         System.out.println("Reading file content: ");
         while ((i = fr.read()) != -1) {
             System.out.print((char) i);
         }
         fr.close();
     } catch (IOException e) {
         System.out.println(e);
     }
 }
}
