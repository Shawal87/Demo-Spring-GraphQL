package com.springGraphQL;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class BookController {
	
	     @QueryMapping
	     public List<Book>books(){
	    	 return Book.books;
	     }
	     
	     @QueryMapping
	     public Book bookById(@Argument Integer id) {
	    	 return Book.getBookById(id);
	     }

}
