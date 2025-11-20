package com.example.LibraryManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import controller.Bookdata;
import controller.Testclass;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.LibraryManagement", "controller"})
public class LibraryManagementApplication {
	@Autowired
	Bookdata b;
//	@Autowired
//	Testclass t;
	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementApplication.class, args);
	}

}
