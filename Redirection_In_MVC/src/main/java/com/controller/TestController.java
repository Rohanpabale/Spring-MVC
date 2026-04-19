package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class TestController {

	public boolean isRegister() {
		return false;
	}

	@RequestMapping(path = "/login")
	public RedirectView getLoginPage() {
		RedirectView rv = new RedirectView();
		boolean isRegister = this.isRegister();

		if (isRegister) {

			rv.setUrl("login");
		} else {
			rv.setUrl("register");
		}
		return rv;
	}

	@RequestMapping("register")
	public String getRegisterPage() {
		return "register";
	}

}
