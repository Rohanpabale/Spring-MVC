package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TestController {
//request handler methods
	@RequestMapping(path = "/")
	public String getIndexPage() {
		return "index";
	}

	@RequestMapping(path = "/login")
	public String getLoginPage() {
		return "login";
	}

	@RequestMapping(path = "/register")
	public String getRegisterPage() {
		return "register";
	}
	
	// using this we can get the data from the the url to backend
	@RequestMapping("path")
	public String getPathVariable(@RequestParam("name") String name) {
		System.out.println(name);
		return "welcome";}
	}
