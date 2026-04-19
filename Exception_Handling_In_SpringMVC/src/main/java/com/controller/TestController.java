package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TestController {
	@RequestMapping("/")
	public String getIndexPage() {
		return "index";
	}

	@RequestMapping("testNull")
	public String lengthCheck() {
		String s = null;
		System.out.println(s.length());
		return "index";
	}

	@RequestMapping("testAny")
	public String indexOutOfBound() {
		String s = "java";
		System.out.println(s.charAt(7));
		return "index";
	}

	@RequestMapping("testNumber")
	public String generateAnyException(@RequestParam("num") int num) {
		System.out.println(10 / num);
		return "index";
	}

	@RequestMapping("testAge")
	public String checkAge(@RequestParam("age") int age) {
		if (age < 18)
			throw new AgeInvalidException("u r not eligible");
		else
			System.out.println("eligible");
		return "index";
	}

	@ExceptionHandler(value = NullPointerException.class)
	public String arithmeticException(NullPointerException e, Model model) {
		System.out.println(e.getMessage());
		model.addAttribute("e", e.getMessage());
		return "error";
	}

	@ExceptionHandler(value = ArithmeticException.class)
	public String arithmeticException(ArithmeticException e, Model model) {
		System.out.println(e.getMessage());
		model.addAttribute("e", e.getMessage());
		return "error";
	}

	@ExceptionHandler(value = AgeInvalidException.class)
	public String arithmeticException(AgeInvalidException e, Model model) {
		System.out.println(e.getMessage());
		model.addAttribute("e", e.getMessage());
		return "error";
	}
}
