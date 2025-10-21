package com.nawaz.entity;

import java.time.LocalDate;

import com.nawaz.enums.TransactionStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(optional = false)
	private Book book;
	
	@ManyToOne(optional = false)
	private Member member;
	
	private LocalDate issuedDate;
	private LocalDate dueDate;
	private LocalDate returnDate;
	
	private Double fineAmount;
	
	@Enumerated(EnumType.STRING)
	private TransactionStatus status;
}
