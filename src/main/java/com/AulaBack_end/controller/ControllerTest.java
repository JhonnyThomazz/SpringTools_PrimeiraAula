package com.AulaBack_end.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ControllerTest {

	@GetMapping("/")
	public String index() {
		return "index.html";
	}

	@GetMapping("/aboutus")
	public String About() {
		return "About.html";
	}
	@GetMapping("/view")
	public String View() {
		return "View.html";
	}
	@GetMapping("/mission")
	public String Mission(){
		return "Mission.html";
	}
	@GetMapping("/values")
	public String Values() {
		return "Values.html";
	}

}
