package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AdharDto;
import com.example.demo.entity.Adhar;
import com.example.demo.service.AdharService;

@RestController
public class AdharController {

	@Autowired
	AdharService as;
	
	
	@PostMapping("adhar")
	public String addAdhar(@RequestBody AdharDto adharDto) {
		as.saveAdhar(adharDto);
		return "Adhar saved";
	}
}
