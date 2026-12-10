package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class Mailamclgcontroller {
	@Autowired
	
	mailamRepo mr;
	
	
	@PostMapping("/saves")
	public String saves(@RequestBody MailamclgEntity m) {
		 mr.save(m);
		 return "success";
		}
	
	@GetMapping("/findall")
	public List<MailamclgEntity> findall() {
		return mr.findAll();
	}
	
	
	@PostMapping("/saveall")
	public List<MailamclgEntity> saveall(@RequestBody List<MailamclgEntity> n) {
		return mr.saveAll(n);
	}
	
	
	@GetMapping("/findbyid/{id}")
	public MailamclgEntity findbyid(@PathVariable int i) {
		return mr.findById(i).get();
	}
	
	
	
	

}
