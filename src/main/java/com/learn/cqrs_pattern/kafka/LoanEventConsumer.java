package com.learn.cqrs_pattern.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.learn.cqrs_pattern.entity.LoanView;
import com.learn.cqrs_pattern.model.LoanCreatedEvent;
import com.learn.cqrs_pattern.repository.LoanViewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanEventConsumer {
	
	private final LoanViewRepository repository;
	
	// Read Model updated async
	@KafkaListener(topics = "loan-created", groupId = "loan-query-group")
	public void handleLoanCreatedEvent(LoanCreatedEvent event){
        LoanView view = new LoanView();

        view.setLoanId(event.getLoanId());
        view.setCustomerId(event.getCustomerId());
        view.setAmount(event.getAmount());
        view.setStatus(event.getStatus());

        repository.save(view);
    }
}
