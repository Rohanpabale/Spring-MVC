package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.entity.Login;
import com.service.LoginService;

@Controller
public class LoginController {
	@Autowired
	LoginService loginService;

	@RequestMapping(path = "/", method = RequestMethod.GET)
	public String getLoginPage() {
		return "index";
	}
@RequestMapping(path="loginSuccess", method=RequestMethod.POST)
	public String loginSuccessHandler(@ModelAttribute Login login, Model model) {
		this.loginService.saveData(login);

		// fetch all data
		List<Login> list = this.loginService.getAllData();
		// send the data on page
		model.addAttribute("loginList", list);
		return "success";
	}
}
