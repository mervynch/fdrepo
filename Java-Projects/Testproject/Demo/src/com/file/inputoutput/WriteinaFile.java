package com.file.inputoutput;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class WriteinaFile {
public static void main (String [] args) {

	try {
		FileWriter fw = new FileWriter("temp.txt");
		fw.write("Hello this is file writter ");
		fw.close();
	} catch (IOException e) {
		System.out.println(e.getMessage());
		e.printStackTrace();
	}
	System.out.println("File written successfully");
	
	
	try {
		FileReader fr =new FileReader("temp.txt");
	int i;
	try {
		while((i=fr.read())!=-1){
			System.out.print((char)i);
			
		}
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

}
