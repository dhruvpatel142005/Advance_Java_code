package com.filemanagement;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriteRead {

	public static void main(String[] args) throws IOException {
		FileWriter fw=new FileWriter("file2.txt");
		String s = "This is File writer/Reade demo using java.";
		fw.write(s);
		fw.flush();
		fw.close();
		
		FileReader fr=new FileReader("file2.txt");
		int i;
		while((i=fr.read())!=-1)
		{
			System.out.print((char)i);
		}
		fr.close();
	}
}
