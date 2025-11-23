package com.christianzambrano.solace_example;

import org.springframework.boot.SpringApplication;

public class TestSolaceExampleApplication {

	public static void main(String[] args) {
		SpringApplication.from(SolaceExampleApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
