package com.Elevatelabs.Task2;

public class Book {
	//Making Instance Variables Private
	private int id;
	private String title;
	private String author;
	private boolean isIssued;
	
	//Constructor
	public Book(int id,String title,String author) {
		this.id=id;
		this.title = title;
		this.author=author;
		this.isIssued = false; // when book is added,make sure that book is available
		
	}
	//getters
	public int getId() {return id;}
	public String getTitle() {return title;}
	public String getAuthor() {return author;}
	public boolean isIssued() { return isIssued; }

	
	//Updating Status of book
	public void issueBook() { isIssued=true;}
	public void  returnBook() { isIssued=false;}
	

}
