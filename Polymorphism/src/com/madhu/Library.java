package com.madhu;

public class Library {

	public static void main(String[] args) {
		LibraryCatalog lc = new LibraryCatalog();
		lc.searchBook("JAVA");
		lc.searchBook("Programming with java ","E.Balaguruswamy");
		lc.searchBook(1002);

	}

}
class LibraryCatalog{
	public void searchBook(String title) {
		System.out.println("Searching by title:" + title);
	}
	public void searchBook(String title, String author) {
		System.out.println("Searching for:" + title + "by author:"+author);
	}
	public void searchBook(int booknum) {
		System.out.println("Searching by booknum:" + booknum);
	}
}
