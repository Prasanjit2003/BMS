package com.bank.bms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication(scanBasePackages = "com.bank.bms")
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
		
		System.out.println("BMS BACKEND STARTED");
		BCryptPasswordEncoder password = new BCryptPasswordEncoder();
		
		System.out.println(password.encode("12345678"));
		System.out.println(password.encode("12345678"));
	}

}
