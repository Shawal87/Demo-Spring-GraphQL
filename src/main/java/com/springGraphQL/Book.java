package com.springGraphQL;

import java.util.Arrays;
import java.util.List;

public record Book(Integer id, 
		            String name,
		            Integer pageCount) {
	
	
	
	public static List<Book> books = Arrays.asList(
			new Book(1,"Quran", 1278),
			new Book(2,"harry potter", 5000),
			new Book(3,"programme", 300),
			new Book(4,"C++", 482)); //  convert a  fixed arrays as list 
	
	
	public static Book getBookById(Integer id) {
		return books.stream()
		.filter( b -> b.id.equals(id))
		.findFirst()
		.orElse(null);
	}

	
}
 


