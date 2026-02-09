package com.in28minutes.microservices.currency_exchange_service;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.retry.annotation.Retry;

@RestController
public class CircuitBreakerController {
	
	private Logger logger = LoggerFactory.getLogger(CircuitBreakerController.class);
	
	@GetMapping("/sample-api")
	@Retry(name="sample-api",fallbackMethod="fallbackResponse")
	//@CircuitBreaker(name="default",fallbackMethod="fallbackResponse")
	//@RateLimiter(name="default")
	//@Bulkhead(name="default")
	public @Nullable String sampleApi() {
		
		logger.info("sample-api request recieved");
		
		ResponseEntity<String> forEntity = new RestTemplate().getForEntity("http://localhost:8080", String.class);
		
		return forEntity.getBody();
	}
	
	public String fallbackResponse(Exception ex) {
		
		return "This is fallback response from resilience4j";
		
	}

}
