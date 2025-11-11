package week9;

public class Book extends LibraryItem implements Borrowable {

	private String author;
	private boolean isBorrowed;
	private String borrower;
	
	public Book(int id, String title, String author)
	{
		super(id, title);
		this.author = author;
		this.isBorrowed = false;
	}
	
	public void borrow(String borrower)
	{
		if(!isBorrowed)
		{
			this.borrower = borrower;
			isBorrowed = true;
		} else {
			
			System.out.println("Sorry, '" + super.getTitle() + "' is currently unavailable.");
		}
	}
	
	public void giveBack()
	{
		isBorrowed = false;
		borrower = "";
	}
	
	public boolean isBorrowed()
	{
		return isBorrowed;
	}

	// getters for Author, Borrower
	public String getAuthor() {
		return author;
	}
	public String getBorrower() {
		return borrower;
	}
	
	@Override
	public String toString()
	{
		return "Book[" + super.getId() + "] " + super.getTitle() + " by " + getAuthor() + " (Borrowed by: " + getBorrower() + " )";
	}
	
	@Override
	public String toDataString()
	{
		return "BOOK;" + getId() + ";" + getTitle() + ";" + author + ";" + isBorrowed() + ";" + getBorrower();
	}
	
	
}
