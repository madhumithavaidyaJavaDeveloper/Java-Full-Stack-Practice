package com.JavaAssignment1;

public class LibraryBook {
	String bookTitle;
	String authorName;
	int bookId;
	String publisher;
	
	public static void main(String[] args) {
		
		LibraryBook lb = new LibraryBook();
		
		System.out.println("Library Book Details");
		System.out.println("--------------------");
		System.out.println("bookTitle: " + lb.bookTitle);
		System.out.println("authorName: " + lb.authorName);
		System.out.println("bookId: " + lb.bookId);
		System.out.println("publisher: " + lb.publisher);
	}
}
