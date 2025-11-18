package week9;

public abstract class LibraryItem {

	
	
	private static int nextId = 1;
	
    private int id;
    private String title;

    // Constructor: assigns a formatted ID and increments the shared counter
    public LibraryItem(String title) {
        this.title = title;
        this.id = nextId++;
    }

    public int getId() { 
        return id; 
    }

    public String getTitle() { 
        return title;  
    }
	
    public abstract String toDataString();
}
