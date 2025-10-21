package com.nawaz.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionDto {

	private Long id;
	private Long bookId;
	private Long memberId;
	
	private LocalDate issuedDate;
	private LocalDate dueDate;
	private LocalDate returnDate;
	
	private Double fineAmount;
	private String status;
}
