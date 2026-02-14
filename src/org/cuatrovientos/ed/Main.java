package org.cuatrovientos.ed;

public class Main {
	
	public static void main(String[] args) {
		Blog blog = new Blog();
		Post post = new Post();
		blog.addPost(post);
		blog.addPost(post);
		blog.addPost(post);
		blog.addPost(post);
		blog.addPost(post);
		blog.addPost(post);
		blog.addPost(post);
		
		Post post1 = new Post();
		blog.addPost(post1);
		
		Post post2 = blog.getPost(1);
		post2.showPost();
		
		Post post3 = blog.getPost(1);
		if (null != post3)
		{
			blog.removePost(1);
		}
		
		for (int i = 0; i < 10; i ++)
		{
			blog.getPost(i).toString();	
		}

	}

}
