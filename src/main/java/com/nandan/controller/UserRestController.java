package com.nandan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRestController {

	//ONLY ADMIN ROLE CAN ACCESS THIS METHOD
	@GetMapping(value = "/admin")
	public String admin() {
		return "<h3> Welcome Admin :) </h3>";
	}
	
	//ADMIN & USER CAN ACCESS THIS METHOD
	@GetMapping(value = "/user")
	public String user() {
		return "<h3> Welcome User :) </h3>";
	}
	
	//EVERYONE CAN ACCESS THIS METHOD
	@GetMapping(value = "/welcome")
	public String welcome() {
		return "<h3> Welcome :) </h3>";
	}
	
	
}
