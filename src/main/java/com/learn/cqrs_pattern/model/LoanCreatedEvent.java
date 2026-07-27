package com.learn.cqrs_pattern.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanCreatedEvent {
	private Long loanId;
	private Long customerId;
	private BigDecimal amount;
	private String status;
}
