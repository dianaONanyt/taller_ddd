package com.tallerbase.taller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.ApplicationEventPublisher;
import com.tallerbase.taller.shared.infrastructure.EventPublisher;

@SpringBootApplication
public class TallerApplication {

	public static void main(String[] args) {
		SpringApplication.run(TallerApplication.class, args);
	}

	@Bean
	public EventPublisher eventPublisher(ApplicationEventPublisher publisher) {
		return new EventPublisher(publisher);
	}

}
