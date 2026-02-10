package com.example.demo.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.Consumer;
@RestController
@RequestMapping("/kafka")
public class RestControllerForKafkaMsg {
	
	@Autowired
	private Consumer consumer;
	
	@GetMapping("/get-course")
	public ResponseEntity<String> getcourse() {
		String response = consumer.getMessage();
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}

}
