package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerController {
	@Autowired
	ProducerConfiguration pc;
	@GetMapping(value="findByName/{a}")
	public String getName(@PathVariable String a)
	{
		pc.sendMsg(a);
		return a+" returned successfully";		
	}

}
