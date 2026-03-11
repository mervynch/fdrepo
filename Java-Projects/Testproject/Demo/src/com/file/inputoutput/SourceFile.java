package com.file.inputoutput;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class SourceFile {
	public static void main(String[] args) throws FileNotFoundException {
		String data;
		try {
			FileOutputStream fos = new FileOutputStream("source.txt");
			data = "Hello , this source file text";
			byte[] bytes = data.getBytes();

			fos.write(bytes);
			fos.close();
			System.out.println("File written successfully");
		} catch (IOException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		try {
		FileInputStream fis = new FileInputStream("source.txt");
		FileOutputStream fos2 = new FileOutputStream("target.txt");
		int byteData;
		
			while ((byteData = fis.read()) != -1) {
				fos2.write(byteData);
					fis.close();
					fos2.close();
					System.out.println("file copied from source to target file");
				
			}}catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			
		
	
	}
}

