package com.nawaz.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class BookDto {

	
	private Long id;
	
	@NotBlank(message = "Title is missing")
	private String title;
	
	@NotBlank(message = "Author is missing")
	private String author;
	@NotBlank(message = "ISBN is missing")
	private String isbn;
	
	@Min(value = 0, message = "Total copies >= 0")
	private Integer totalCopies = 0;
	
	@Min(value = 0, message = "AvaiiableCopies Can not be negative")
	private Integer avaiiableCopies = 0;
	
}
