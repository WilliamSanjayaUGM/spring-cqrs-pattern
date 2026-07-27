package com.learn.cqrs_pattern.entity;

import java.math.BigDecimal;

import com.learn.cqrs_pattern.enums.LoanStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Write Purpose Entity
@Entity
@Table(name = "loans")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Loan {
	
	 @Id
	 @GeneratedValue
	 private Long id;

	 private Long customerId;

	 private BigDecimal amount;

	 @Enumerated(EnumType.STRING)
	 private LoanStatus status;
}
