package com.example.demo.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.model.Courses;

@Service
public class Consumer {
	
	
	private String message;
	
	@KafkaListener(topics ="dwaraka1", groupId ="dwaraka_group")
	public void getmsg(Courses course){
		
		message = "Message received from topic: " + course;
		
		System.out.println(message);
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	
}
