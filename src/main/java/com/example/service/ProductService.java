package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.ProductDTO;
import com.example.entity.Product;
import com.example.exception.CategoryNotFoundException;
import com.example.mapper.ProductMapper;
import com.example.repository.ProductRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductService {

	private ProductRepository repository;

	private ProductMapper mapper;

	public ProductDTO saveProduct(ProductDTO productDTO) {
		// TODO Auto-generated method stub
		Product product = mapper.toEntity(productDTO);
		Product savedProduct = repository.save(product);
		return mapper.toDto(savedProduct);

	}

	/*
	 * public List<ProductDTO> getProducts() { // TODO Auto-generated method stub
	 * return repository .findAll() .stream() .map(p -> mapper.toDto(p)) .toList();
	 * 
	 * }
	 */

	/*
	 * without stream api 
	 * public List<ProductDTO> getProducts() 
	 * { 
	 * List<Product> products = repository.findAll(); 
	 * List<ProductDTO> dtos = new ArrayList<>();
	 * 
	 * for (Product p : products) 
	 * { 
	 * dtos.add(mapper.toDto(p)); 
	 * // using your ProductMapper 
	 * }
	 * 
	 * return dtos; 
	 * }
	 * 
	 * 
	 * 
	 */

	public ProductDTO getProductById(Integer id) throws CategoryNotFoundException {
		// TODO Auto-generated method stub
		Product existingProduct = repository.findById(id)
				.orElseThrow(() -> new CategoryNotFoundException("product id is not found with the given id: " + id));
	
		return mapper.toDto(existingProduct);
	
	}

	public ProductDTO updateProductById(Integer id, ProductDTO productDTO) throws CategoryNotFoundException {

		Product existingProduct = repository.findById(id)
				.orElseThrow(() -> new CategoryNotFoundException("product id is not found with the given id:" + id));

		existingProduct.setProductName(productDTO.getProductName());
		existingProduct.setProductDescription(productDTO.getProductDescription());
		existingProduct.setProductQuantity(productDTO.getProductQuantity());

		return mapper.toDto(repository.save(existingProduct));
	}

	public String deleteProductById(Integer id) throws CategoryNotFoundException {
		Product existingProduct = repository.findById(id)
				.orElseThrow(() -> new CategoryNotFoundException("product id not found with the given id: " + id));

		if (existingProduct.getProductId() == id)

			repository.deleteById(id);

		return "product got deleted successfully with the given id: " + id;

	}

}
