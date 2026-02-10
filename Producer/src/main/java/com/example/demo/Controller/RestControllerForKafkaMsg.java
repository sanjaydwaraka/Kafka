package com.example.demo.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.Producer;
import com.example.model.Courses;

@RestController
@RequestMapping("/kafka")
public class RestControllerForKafkaMsg {
	
	@Autowired
	private Producer producer;
	
	@PostMapping("/add-course")
	public ResponseEntity<String> addcourse(@RequestBody Courses course) {
		String response = producer.sendMessageToTopic(course);
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}

}
