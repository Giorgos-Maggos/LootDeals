package com.lootdeals;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // ΕΝΕΡΓΟΠΟΙΗΣΗ ΤΩΝ SCHEDULED TASKS
public class LootDealsBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(LootDealsBackendApplication.class, args);
	}

}