package com.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandling {
	@ExceptionHandler(value = Exception.class)
	public String anyException(Exception e, Model model) {
		model.addAttribute("e", e.getMessage());
		return "error";
	}
}
