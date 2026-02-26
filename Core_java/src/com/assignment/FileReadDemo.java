package com.assignment;
import java.io.FileInputStream;
import java.io.IOException;

public class FileReadDemo {
    public static void main(String[] args) {

        try {
            FileInputStream fis = new FileInputStream("demo.txt");
            int data;

            System.out.println("Reading file content:");

            while ((data = fis.read()) != -1) {
                System.out.print((char) data);
            }

            fis.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}