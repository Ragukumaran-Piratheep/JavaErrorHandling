import java.io.*;

public class FileReaderDemo1 {
    public static void main(String[] args) {

        System.out.println("Welcome to FileReaderDemo!");
        System.out.println("--------------------------------");

        // Try-with-resources = auto-closes the file (clean & modern)
        try {
            // Check if filename is provided
            if (args.length == 0) {
                throw new ArrayIndexOutOfBoundsException();
            }

            String filename = args[0];
            System.out.println("Attempting to read file: " + filename);
            System.out.println();

            BufferedReader br = new BufferedReader(new FileReader(filename));

            String line;
            int lineNumber = 1;

            // Read file line by line
            while ((line = br.readLine()) != null) {
                System.out.printf("%02d | %s%n", lineNumber++, line);
            }

            System.out.println();
            System.out.println("File read successfully!");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Oops! No file name provided.");
            System.out.println("Usage: java FileReaderDemo <filename>");

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            System.out.println("Make sure the file exists and the name is correct.");

        } catch (IOException e) {
            System.out.println("An I/O error occurred while reading the file.");
            System.out.println("Error details: " + e.getMessage());

        } finally {
            System.out.println("--------------------------------");
            System.out.println("Program finished. Goodbye!");
        }
    }
}
