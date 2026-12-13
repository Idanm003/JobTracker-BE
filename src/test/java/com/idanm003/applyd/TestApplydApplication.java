package com.idanm003.applyd;

import org.springframework.boot.SpringApplication;

public class TestApplydApplication {

	public static void main(String[] args) {
		SpringApplication.from(ApplydApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
