package com.filemanagement;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class FileinputOutputDemo {
	public static void main(String[] args) throws IOException {
		FileOutputStream fos=new FileOutputStream("file1.txt");
		String s="This is File input/output demo using java.";
		byte b[]=s.getBytes();
		fos.write(b);
		fos.flush();
		fos.close();
		System.out.println("File Written Successfully.");
		
		FileInputStream fis=new FileInputStream("file1.txt");
		int i;
		while((i=fis.read())!=-1)
		{
			System.out.print((char)i);
		}
		fis.close();
	}
}
