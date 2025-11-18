package week9;

//import java.util.ArrayList;
import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {

    	Library library = new Library();

    	//library.loadFromFile("books.txt");
    	//library.listItems();
       
        Scanner input = new Scanner(System.in);

        int choice;

        do {
            printMenu();
            System.out.print("Enter choice: ");

            // Basic guard against non-int input
            while (!input.hasNextInt()) {
                System.out.println("Please enter a number from the menu.");
                input.nextLine();
            }
            choice = input.nextInt();
            input.nextLine(); // clear newline

            switch (choice)
            {
                case 1:
                    library.loadFromFile("books.txt");
                    break;

                case 2:
                    library.listItems();
                    break;

                case 3:
                    library.saveToFile("books_output.txt");
                    break;

                case 4:
                    System.out.println("Exiting LibraryApp. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-4.");
            }

            System.out.println();

        } while (choice != 4);

        input.close();
    }

    private static void printMenu() 
    {
    	
        System.out.println("===== Library Menu =====");
        System.out.println("1. Load books from file");
        System.out.println("2. List all books");
        System.out.println("3. Save books to file books_ouput.txt");
        System.out.println("4. Exit");
        System.out.println("========================");
    }
        
    
}