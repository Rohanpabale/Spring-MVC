package com.mvc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.mvc.entity.Student;
import com.mvc.service.StudentService;

@Controller
public class StudentController {
	@Autowired
	private StudentService studentService;

	@RequestMapping(path = "/")
	public String getIndexPage() {
		return "index";

	}

	@RequestMapping(path = "/addStudent")
	public String getAddStudentForm() {
		return "addStudent";
	}

	@RequestMapping(path = "/addSuccess", method = RequestMethod.POST)
	public String addStudentSuccess(@ModelAttribute Student student, Model model) {
		this.studentService.saveNewStudent(student);
		List<Student> listOfStudent = this.studentService.getAllStudentData();
		model.addAttribute("listOfStudent", listOfStudent);

		return "display";
	}

	@RequestMapping(path = "display")
	public String getAllData(Model model) {
		List<Student> listOfStudent = this.studentService.getAllStudentData();
		model.addAttribute("listOfStudent", listOfStudent);
		return "display";
	}

	@RequestMapping(path = "/delete/{id}")
	public String deleteDataById(@PathVariable("id") int id, Model model) {
		// get student data by id
		Student student = this.studentService.getStudentById(id);
		// delete student data by id
		this.studentService.deleteData(student);
		// get and display remaining data
		List<Student> listOfStudent = this.studentService.getAllStudentData();
		model.addAttribute("listOfStudent", listOfStudent);
		return "display";
	}

	@RequestMapping(path = "/update/{id}")
	public String update(@PathVariable("id") int id, Model model) {
		// get data of the id
		Student student = this.studentService.getStudentById(id);
		model.addAttribute("student", student);
		return "updateForm";
	}

	@RequestMapping(path = "update/updateSuccess", method = RequestMethod.POST)
	public String updateSuccess(@ModelAttribute Student student, Model model) {
		this.studentService.updateData(student);

		// get updated data
		List<Student> listOfStudent = this.studentService.getAllStudentData();
		model.addAttribute("listOfStudent", listOfStudent);
		return "display";
	}
	
	 @RequestMapping("/index")
	    public String homePage() {
	        return "index";   // 
	    }
}
