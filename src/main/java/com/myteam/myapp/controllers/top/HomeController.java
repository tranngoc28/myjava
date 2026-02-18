package com.myteam.myapp.controllers.top;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/home")
	public String home() {
		return "index";
	}
}

//TEST EXCEPTION
//@Controller
//public class HomeController {
//
//	private final TestService testService;
//
//	public HomeController(TestService testService) {
//		this.testService = testService;
//	}
//
//	@GetMapping("/test/screen")
//	public String testScreen() {
//		testService.testScreenError();
//		return "index";
//	}
//
//	@GetMapping("/test/page")
//	public String testPage() {
//		testService.testPageError();
//		return "index";
//	}
//
//	@GetMapping("/test500")
//	public String test() {
//		int x = 1 / 0;
//		return "home";
//	}
//
//	@GetMapping("/home")
//	public String home() {
//		return "index";
//	}
//}