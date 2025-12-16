package com.tracking.eventsourcing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class TrackingEventServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrackingEventServiceApplication.class, args);
	}

}
