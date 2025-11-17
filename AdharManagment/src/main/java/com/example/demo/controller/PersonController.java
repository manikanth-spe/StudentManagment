package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Person;
import com.example.demo.service.PersonService;

@RestController
public class PersonController {

	@Autowired
	PersonService ps;
	
	@PostMapping("person")
	public String addPerson(@RequestBody Person p) {
		
		ps.savePerson(p);
		return "Person saved";
	}
}
