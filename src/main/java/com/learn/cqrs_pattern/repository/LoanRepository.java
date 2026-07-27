package com.learn.cqrs_pattern.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.cqrs_pattern.entity.Loan;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long>{

}
