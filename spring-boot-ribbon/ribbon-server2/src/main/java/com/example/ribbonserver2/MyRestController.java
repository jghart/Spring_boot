package com.example.ribbonserver2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

	@Autowired
	Environment environment;

	@GetMapping("/")
	public String health() {
		return "I am Ok - Server 2";
	}

	@GetMapping("/backend")
	public String backend() {
		System.out.println("Inside MyRestController (Server 2)::backend...");

		String serverPort = environment.getProperty("local.server.port");

		System.out.println("Port : " + serverPort);

		return "Hello from Backend!!! [SERVER 2] Host : localhost :: Port : " + serverPort;
	}
}
