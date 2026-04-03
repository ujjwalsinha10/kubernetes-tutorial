package com.k8sexample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class K8sexampleApplication {

	@GetMapping("/message")
	public String displayMessage(){
		return "Congratulations on successfully deploying to kubernetes!!";
	}

	public static void main(String[] args) {
		SpringApplication.run(K8sexampleApplication.class, args);
	}

}
