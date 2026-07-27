package com.learn.cqrs_pattern.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.cqrs_pattern.entity.LoanView;

@Repository
public interface LoanViewRepository extends JpaRepository<LoanView, Long> {
	
	List<LoanView> findByCustomerId(Long customerId);
}
