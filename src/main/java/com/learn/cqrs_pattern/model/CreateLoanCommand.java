package com.learn.cqrs_pattern.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateLoanCommand {
	private Long customerId;
	private BigDecimal amount;
}
