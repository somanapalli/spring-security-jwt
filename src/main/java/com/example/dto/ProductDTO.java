package com.example.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

	@NotBlank(message = "Product name cannot be empty")
	@Size(min = 3, max = 50, message = "Product name must be between 3 and 50 characters")
	private String productName;
	@NotBlank(message = "Product description cannot be empty")
	@Size(min = 5, max = 200, message = "Description must be between 5 and 200 characters")
	private String productDescription;

	@NotNull(message = "Product quantity cannot be null")
	@Min(value = 1, message = "Product quantity must be at least 1")
	private Integer productQuantity;
	
	private String categoryName;
}
