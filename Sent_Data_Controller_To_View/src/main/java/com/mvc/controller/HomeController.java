package com.mvc.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
//	@RequestMapping(path = "/")
//	public String getIndexPage(Model model) {
//		model.addAttribute("id", 101);
//		model.addAttribute("name", "abhishek sharma");
//		
//		List<Integer> l = new ArrayList<Integer>();
//		l.add(1000);
//		l.add(2000);
//		l.add(3000);
//		
//		model.addAttribute("list", l);
//		model.addAttribute("height", 160.5);
//		model.addAttribute("student", new Student(101,"pooja"));
//		return "index";
//	}
	@RequestMapping(path="/")
	public ModelAndView getIndexPage() {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("id", 105);
		modelAndView.addObject("name", "shivam dubey");
		List<Integer> l= new ArrayList<Integer>();
		l.add(10000);
		l.add(20000);
		l.add(30000);
		modelAndView.addObject("list",l);
		modelAndView.addObject("height", 170.5);
		modelAndView.addObject("student", new Student(101, "pooja"));
		modelAndView.setViewName("index");
		
		List<Student> st= new ArrayList<Student>();
		st.add(new Student(102, "ram"));
		st.add(new Student(103, "ramesh"));
		st.add(new Student(104, "suresh"));
		modelAndView.addObject("list1",st);
		
		modelAndView.setViewName("index");
		
		return modelAndView;
		
	}
}
