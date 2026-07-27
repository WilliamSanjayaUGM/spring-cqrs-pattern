package com.learn.cqrs_pattern.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learn.cqrs_pattern.entity.LoanView;
import com.learn.cqrs_pattern.repository.LoanViewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanQueryService {
	
	private final LoanViewRepository repository;
	
	public LoanView getLoanById(Long loanId) {
		return repository.findById(loanId).orElseThrow();
	}
	
	public List<LoanView> getCustomerLoans(Long customerId) {
		return repository.findByCustomerId(customerId);
	}
}
