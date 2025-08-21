package com.actuator.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingsController {
	
	
	@GetMapping("/Message")
	public String getMethodName()
	{
		return "Welcome to String actuator";
		
	}
	
	@GetMapping("/helloWorld")
	public String showData()
	{
		return "welcome to the new Wrold";
	}
	
	@GetMapping("/greet")
		public String getData()
		{
			return "Good evening everyone";
		}
	
	@GetMapping("/userDetails")
	public String userdetails()
	{
		return "user";
	}
	
	
	

}
