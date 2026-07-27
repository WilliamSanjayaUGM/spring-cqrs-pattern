package com.learn.cqrs_pattern.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.cqrs_pattern.entity.LoanView;
import com.learn.cqrs_pattern.service.LoanQueryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/loan-query")
@RequiredArgsConstructor
public class LoanQueryController {
	
	private final LoanQueryService service;
	
	@GetMapping("/{id}")
	public LoanView getLoan(@PathVariable Long id) {
		return service.getLoanById(id);
	}
	
	@GetMapping("/customer/{customerId}")
    public List<LoanView> getCustomerLoans(@PathVariable Long customerId){

        return service.getCustomerLoans(customerId);
    }
}
