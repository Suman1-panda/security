package security.example.security.controller;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class DemoController {
	
	@GetMapping("/hi")
	public String hi() {
		return "HI from spring boot";
	}
	
	
	@PostMapping("/hello")
	public String hello() {
		return "HELLO from spring boot";
	}
	
	@GetMapping
	public String csrfToken(HttpServletRequest request) {
		CsrfToken token = (CsrfToken) request.getAttribute("_csrf");
		return token.getToken();
	}
	
	


}
