package com.file.inputoutput;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Count {

	    public static void main(String[] args) {

	        int wordCount = 0;
	        int charCount = 0;

	        try {
	            BufferedReader br = new BufferedReader(new FileReader("data.txt"));
	            String line;

	            while ((line = br.readLine()) != null) {

	                // Count characters (excluding newline)
	                charCount += line.length();

	                // Split line into words
	                String[] words = line.trim().split("\\s+");

	                // If line is not empty
	                if (!line.trim().isEmpty()) {
	                    wordCount += words.length;
	                }
	            }

	            br.close();

	            System.out.println("Total Words: " + wordCount);
	            System.out.println("Total Characters: " + charCount);

	        } catch (IOException e) {
	            System.out.println("Error reading file: " + e.getMessage());
	        }
	    }
	}
