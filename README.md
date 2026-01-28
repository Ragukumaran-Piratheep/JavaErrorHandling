# JavaErrorHandling
Problem Description
Write a Java program that reads and displays the contents of a text file.
The filename is passed as a command-line argument.

The program should handle the following exceptions:

ArrayIndexOutOfBoundsException – if no filename is provided

FileNotFoundException – if the specified file does not exist

IOException – if an input/output error occurs while reading the file

A finally block must be used to close the file resource.

Use the below code to start:


import java.io.*;

public class FileReaderDemo {
    public static void main(String[] args) {
        BufferedReader br = null;

            // Step 1: Get filename from command line
            String filename = args[0];

            // Step 2: Open the file
            br = new BufferedReader(new FileReader(filename));

            // Step 3: Read and display file content
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

     }

}

Example usage: java FileReaderDemo data.txt
