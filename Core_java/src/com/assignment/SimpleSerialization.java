package com.assignment;
import java.io.*;

class Person implements Serializable {
 int age;
 String name;

 Person(int age, String name) {
     this.age = age;
     this.name = name;
 }
}

public class SimpleSerialization {
 public static void main(String[] args) {

     try {
         Person p1 = new Person(21, "Dhruv");

         ObjectOutputStream oos =new ObjectOutputStream(new FileOutputStream("person.txt"));
         oos.writeObject(p1);
         oos.close();
         System.out.println("Object Saved Successfully!");
         
         ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.txt"));
         Person p2 = (Person) ois.readObject();
         ois.close();
         System.out.println("Object Read Successfully!");
         System.out.println("Age: " + p2.age);
         System.out.println("Name: " + p2.name);

     } catch (Exception e) {
         System.out.println(e);
     }
 }
}
