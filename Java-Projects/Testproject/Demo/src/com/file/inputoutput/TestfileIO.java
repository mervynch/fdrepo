package com.file.inputoutput;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class TestfileIO {
	public static void main(String[] args) throws IOException {
		// writing to a file
		String fileName = "data.txt";
		FileOutputStream out = null;
		try {
			out = new FileOutputStream(fileName);
			String msgs = "Hi iam Mervyn";
			// convert msgs to bye array bec2 write byte array paramter
			byte[] arr = msgs.getBytes();

			out.write(arr);
			System.out.println("data ");

		} catch (FileNotFoundException e) {

			e.printStackTrace();
		} finally {
			out.close();
			System.out.println("Reading from file");
			FileInputStream fis = new FileInputStream(fileName);
			int byteData;
			while ((byteData = fis.read()) != -1) {
				System.out.print((char) byteData);
			}
		}

	}

}