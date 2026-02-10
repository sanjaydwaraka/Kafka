package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.model.Courses;

@Service
public class Producer {
	
	@Autowired
	private KafkaTemplate<String, Courses> kafkatemplate;
	
	public String sendMessageToTopic(Courses course){
		kafkatemplate.send("dwaraka1", "course", course);
		
		return "Course message sent to kafka server successfully";
	}
	
}
