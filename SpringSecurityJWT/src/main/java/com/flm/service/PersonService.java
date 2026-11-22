package com.flm.service;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.flm.dao.PersonRepository;
import com.flm.model.Person;

@Service
public class PersonService {
	
	@Autowired
	PersonRepository personRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	public Person signup(Person person) {
		
		@Nullable
		String encodedPassword = passwordEncoder.encode(person.getPassword());
		
		person.setPassword(encodedPassword);
		return personRepository.save(person);
	}
	
	public String login(Person person) {
		try {
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(person.getUsername(), person.getPassword()));
		}
		catch(Exception exception) {
			return null;
		}
	}

}
