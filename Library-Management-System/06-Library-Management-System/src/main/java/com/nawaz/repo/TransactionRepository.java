package com.nawaz.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nawaz.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

	List<Transaction> findByMemberId(Long memberId);
	List<Transaction> findByBookId(Long bookId);
}
