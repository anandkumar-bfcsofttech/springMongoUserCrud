package com.learning.springMongoUserCrud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@Controller
public class SpringMongoUserCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringMongoUserCrudApplication.class, args);
	}
	
	@GetMapping("/")
	public String home() {
		return "redirect:/login";
	}

}
