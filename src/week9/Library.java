package week9;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
	
	
    private ArrayList<LibraryItem> items = new ArrayList<>();

 
    public Library() {
        // Nothing special to do here yet
    }

    
    public void addBook(String title, String author) {
        Book book = new Book(title, author);

        // TODO: Add the Book to the ArrayList
        items.add(book);
        
        System.out.println("Added: " + book);
    }

    
    public void listItems() {
        if (items.isEmpty()) {
            System.out.println("No items in the library.");
            return;
        }

        for (LibraryItem item : items) {
            // TODO: Print each item here
        	System.out.println(item);
        }
    }


    public ArrayList<LibraryItem> getItems() {
        return items;
    }
    
    
    public void loadFromFile(String fileName)
    {
    	File file = new File(fileName);

        try (Scanner sc = new Scanner(file)) {

            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                
                if (line.isEmpty()) {
                    continue; // skip blank lines
                }

                String[] parts = line.split(";");

                // simple defensive check
                if (parts.length == 2) {
                	
                    String title   = parts[0].trim();
                    String author = parts[1].trim();

                    items.add(new Book(title, author));
                    
                } else {
                    System.out.println("Skipping malformed line: " + line);
                }
            }
            
            System.out.println("Successfully read " + items.size() + " books from file.");

        } catch (FileNotFoundException e) {
            System.out.println("Could not find file: " + fileName + " (" + e.getMessage() + ")");
        }

        //return items;
    }
    
    
    public void saveToFile(String fileName) {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {

            for (LibraryItem i : items)
            {
                out.println(i.toDataString());
            }

            System.out.println("File overwritten successfully.");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
    
}
