package org.cuatrovientos.ed;

import java.util.ArrayList;

public class Blog {
	private ArrayList<Post> post;
	
	public Blog() {
		post=new ArrayList<Post>();
	}
	
	public void addPost(Post post) {
		this.post.add(post);
	}
	
	public Post getPost(int index) {
		return post.get(index);
	}
	
	public void removePost(int index) {
		this.post.remove(index);
	}
}
