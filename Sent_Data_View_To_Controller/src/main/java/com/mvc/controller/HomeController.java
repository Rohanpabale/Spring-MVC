package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HomeController {
	@RequestMapping(path = "/")
	public String getIndexPage() {
		return "index";
	}

	@RequestMapping(path="loginSuccess", method = RequestMethod.POST)
	public String loginSuccessHandler(@ModelAttribute Login login, Model model) {
		System.out.println(login.getUsername()+" "+login.getPassword());
		model.addAttribute("username", login.getUsername());
		model.addAttribute("password", login.getPassword());
		return "success";
	}
}
