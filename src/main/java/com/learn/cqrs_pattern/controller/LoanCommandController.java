package com.learn.cqrs_pattern.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.cqrs_pattern.model.CreateLoanCommand;
import com.learn.cqrs_pattern.service.LoanCommandService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/loan")
@RequiredArgsConstructor
public class LoanCommandController {
	
	private final LoanCommandService commandService;
	
	@PostMapping
	public Long createLoan(@RequestBody CreateLoanCommand command) {
		return commandService.createdLoan(command);
	}
}
