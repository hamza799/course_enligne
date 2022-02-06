package net.javaguides.springboot.springsecurity;

import javax.annotation.Resource;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import net.javaguides.springboot.springsecurity.web.FileStorage;

@SpringBootApplication
public class Application {

	

	@Resource
	FileStorage fileStorage;
	
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}

