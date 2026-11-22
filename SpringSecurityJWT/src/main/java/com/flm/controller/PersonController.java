package com.flm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.flm.model.Person;
import com.flm.service.PersonService;

@RestController
public class PersonController {
	
	@Autowired
	PersonService personService;

	@PostMapping("/signup")
	public Person signup(@RequestBody Person person) {
		
		return personService.signup(person);
	}
	
	@GetMapping("/login")
	public String login(@RequestBody Person person) {
		
	}
}
