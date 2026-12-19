package com.furkanacademy;

import org.springframework.boot.SpringApplication;

public class TestFurkanAcademyApplication {

	public static void main(String[] args) {
		SpringApplication.from(FurkanAcademyApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
