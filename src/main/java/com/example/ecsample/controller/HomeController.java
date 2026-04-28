package com.example.ecsample.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/") // url
	public String home() {
		// templates/home.html を表示する
		return "home"; // 表示する内容
	}
}
