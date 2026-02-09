package com.in28minutes.microservices.currency_conversion_service;

import java.math.BigDecimal;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@Configuration(proxyBeanMethods = false)
class RestClientConfiguration {

    @Bean
	RestClient restClient(RestClient.Builder builder) {
        return builder.build();
    }
}

@RestController
public class CurrencyConversionController {
	
	@Autowired
	private RestClient restClient;
	
	@Autowired
	private CurrencyExchangeProxy currencyExchangeProxy;
	
	@GetMapping("/currency-conversion/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConverter getCurrencyConversion(@PathVariable String from, 
			@PathVariable String to, @PathVariable BigDecimal quantity) {
		
				HashMap<String,String> uriVariable = new HashMap<>();
				uriVariable.put("from",from);
				uriVariable.put("to", to);
				
		        CurrencyConverter currencyConverter = restClient.get()
		                .uri("http://localhost:8000/currency-exchange/from/{from}/to/{to}", uriVariable)
		                .retrieve()
		                .body(CurrencyConverter.class);
		
		return new CurrencyConverter(currencyConverter.getId(),
				from,to,quantity,
				currencyConverter.getConversionMultiple(),
				quantity.multiply(currencyConverter.getConversionMultiple()),
				currencyConverter.getEnvironment()+ " "+"from RestClient");
		
		
	}
	
	@GetMapping("/currency-conversion-feign/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConverter getCurrencyConversionByFeign(@PathVariable String from, 
			@PathVariable String to, @PathVariable BigDecimal quantity) {
		
		CurrencyConverter currencyConverter = currencyExchangeProxy.retriveExchange(from, to);
		
		return new CurrencyConverter(currencyConverter.getId(),
				from,to,quantity,
				currencyConverter.getConversionMultiple(),
				quantity.multiply(currencyConverter.getConversionMultiple()),
				currencyConverter.getEnvironment()+ " "+"from Feign");
		
	}

}
