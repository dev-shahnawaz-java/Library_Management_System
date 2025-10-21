package com.nawaz.service;

import com.nawaz.dto.TransactionDto;

public interface TransactionService {

	TransactionDto issueBook(Long bookId, Long memberId);

	TransactionDto returnBook(Long transactionId);

	TransactionDto getById(Long id);
}
