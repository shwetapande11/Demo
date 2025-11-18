package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class EmployeeController {

	@GetMapping("gethome")
	String homePage() {

		return "home";
	}

	@GetMapping("register")
	public String register() {

		return "register";
	}

}
