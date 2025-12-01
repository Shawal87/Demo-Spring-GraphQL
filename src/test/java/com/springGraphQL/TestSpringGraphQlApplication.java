package com.springGraphQL;

import org.springframework.boot.SpringApplication;

public class TestSpringGraphQlApplication {

	public static void main(String[] args) {
		SpringApplication.from(SpringGraphQlApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
