package org.cuatrovientos.ed;

public class Post {
	
	private String content;
	private String title;
	
	public Post() {
		content = "nsfjnsdnfdsnanfkjasvnkjs";
		title = "nasknkasn";
	}
	
	public String showPost() {
		return this.toString();
	}
	
	public String toString() {
		
		return title+" "+content;
	}
}
