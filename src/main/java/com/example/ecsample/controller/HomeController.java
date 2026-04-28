package com.example.ecsample.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

	@GetMapping("/") // url
	@ResponseBody
	public String home() {
		return "Hello, Spring!"; // 表示する内容
	}
}
