package com.plurulsight.springboot.tickets;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class TicketsApplication {

	public static void main(String[] args) {
		// Force JVM timezone to Asia/Kolkata
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
		SpringApplication.run(TicketsApplication.class, args);
	}

}
