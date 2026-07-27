package com.learn.cqrs_pattern.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.learn.cqrs_pattern.model.LoanCreatedEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanEventProducer {
	private final KafkaTemplate<String, Object> kafkaTemplate;
	
	private static final String TOPIC = "loan-created";
	
	public void publishLoanCreatedEvent(LoanCreatedEvent event) {
		kafkaTemplate.send(TOPIC, event.getLoanId().toString(), event);
	}
}
