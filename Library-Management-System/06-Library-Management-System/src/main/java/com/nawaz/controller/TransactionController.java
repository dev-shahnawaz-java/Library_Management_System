package com.nawaz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nawaz.dto.TransactionDto;
import com.nawaz.payload.ApiResponse;
import com.nawaz.service.TransactionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

	@Autowired
	private TransactionService transactionService;
	
	@PostMapping("/issue")
	public ResponseEntity<ApiResponse<TransactionDto>> issue(@RequestParam Long bookId, @RequestParam Long memberId){
		return ResponseEntity.ok(ApiResponse.success("issued", transactionService.issueBook(bookId, memberId)));
	}
	
	@PostMapping("/{id}/return")
	public ResponseEntity<ApiResponse<TransactionDto>> returned(@PathVariable Long transactionId){
		return ResponseEntity.ok(ApiResponse.success("Returned", transactionService.returnBook(transactionId)));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<TransactionDto>> getById(@PathVariable Long id){
		return ResponseEntity.ok(ApiResponse.success("Fetched", transactionService.getById(id)));
	}
}
