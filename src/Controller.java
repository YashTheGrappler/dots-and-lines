package learning;

import java.io.*;
import java.util.*;

class Controller {
	static void outputDirectoryCheck(String path) throws IOException {
		File outputDirectory = new File(path).getParentFile();
		if (!outputDirectory.exists()) {
			boolean created = outputDirectory.mkdirs();
            if (!created) {
            	IOException e = new IOException("Unable to create directory - " + outputDirectory.getAbsolutePath());
                throw e;
            }
		}
	}
	
	static int readIntInput(Scanner scanner, String prompt) {
	    while (true) {
	        System.out.print(prompt);
	        try {
	            return scanner.nextInt();
	        } catch (Exception e) {
	            System.out.println("Invalid input! Try again.");
	        } finally {
	            scanner.nextLine();
	        }
	    }
	}
	
	static String readStringInput(Scanner scanner, String prompt) {
	    while (true) {
	        System.out.print(prompt);
	        try {
	            return scanner.next();
	        } catch (Exception e) {
	            System.out.println("Invalid input! Try again.");
	        } finally {
	            scanner.nextLine();
	        }
	    }
	}
}