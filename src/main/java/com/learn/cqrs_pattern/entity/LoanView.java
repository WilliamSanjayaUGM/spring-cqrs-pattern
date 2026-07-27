package com.learn.cqrs_pattern.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//Read Purpose Entity
@Entity
@Table(name = "loan_view")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoanView {
	
	 @Id
	 private Long loanId;
	 
	 private Long customerId;
	 private BigDecimal amount;
	 private String status;
}
