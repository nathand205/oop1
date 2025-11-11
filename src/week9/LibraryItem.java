package week9;

public abstract class LibraryItem {

    private final int id;
    private final String title;

    // Constructor: assigns a formatted ID and increments the shared counter
    public LibraryItem(int id, String title) {
        this.title = title;
        this.id = id;
    }

    public int getId() { 
        return id; 
    }

    public String getTitle() { 
        return title;  
    }
	
    public abstract String toDataString();
}
