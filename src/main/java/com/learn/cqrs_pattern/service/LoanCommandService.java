package com.learn.cqrs_pattern.service;

import org.springframework.stereotype.Service;

import com.learn.cqrs_pattern.entity.Loan;
import com.learn.cqrs_pattern.enums.LoanStatus;
import com.learn.cqrs_pattern.kafka.LoanEventProducer;
import com.learn.cqrs_pattern.model.CreateLoanCommand;
import com.learn.cqrs_pattern.model.LoanCreatedEvent;
import com.learn.cqrs_pattern.repository.LoanRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanCommandService {
	private final LoanRepository loanRepository;
	private final LoanEventProducer eventProducer;
	
	@Transactional
	public Long createdLoan(CreateLoanCommand command) {
		Loan loan = new Loan();
		loan.setCustomerId(command.getCustomerId());
        loan.setAmount(command.getAmount());
        loan.setStatus(LoanStatus.PENDING);

        Loan saved = loanRepository.save(loan);

        LoanCreatedEvent event =
                new LoanCreatedEvent(
                        saved.getId(),
                        saved.getCustomerId(),
                        saved.getAmount(),
                        saved.getStatus().name()
                );

        eventProducer.publishLoanCreatedEvent(event);

        return saved.getId();
	}
}
