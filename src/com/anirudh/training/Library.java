package com.anirudh.training;

public class Library {

	String title;
	String name;
	int noOfPages;
	
	public void setBookTitle(String title) {
	this.title = title;
	}
	
	public void setAuthorsName(String name) {
		this.name = name;
		}
	
	public void setPagesNo(int noOfPages) {
		this.noOfPages = noOfPages;
		}
	
	public void displayBookDetails() {
		System.out.println(" BookTitle = "+ this.title );
		System.out.println(" Authors Name = "+ this.name );
		System.out.println(" Number of Pages = "+ this.noOfPages);
	}

}
