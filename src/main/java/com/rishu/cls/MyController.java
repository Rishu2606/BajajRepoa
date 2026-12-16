package com.rishu.cls;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	@GetMapping("/get")
	public String getData() {

	    System.out.println("GET Method Called");

	    return "Hello from GET Method";
	}
	
	
	
}
