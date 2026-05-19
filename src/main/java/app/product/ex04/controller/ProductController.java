package app.product.ex04.controller;

import app.product.ex04.model.entity.Product;
import app.product.ex04.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products/")
public class ProductController {
	@Autowired
	private ProductRepository productRepository;
	@GetMapping
	public List<Product> findAll() {
		return productRepository.findAll();
	}
	@PostMapping("/add")
	public ResponseEntity<Product> addProduct(@RequestBody Product product) {
		productRepository.save(product);
		return new  ResponseEntity<>(product, HttpStatus.CREATED);
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody Product product) {
		Optional<Product> optional = productRepository.findById(id);
		if (optional.isPresent()) {
			Product existingProduct = optional.get();
			existingProduct.setName(product.getName());
			existingProduct.setPrice(product.getPrice());
			productRepository.save(existingProduct);
			return new ResponseEntity<>("Cập nhật thành công", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Không tìm thấy sản phẩm",HttpStatus.NOT_FOUND);
		}
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
		Optional<Product> optional = productRepository.findById(id);
		if (optional.isPresent()) {
			Product existingProduct = optional.get();
			productRepository.delete(existingProduct);
			return new ResponseEntity<>("Xóa sản phẩm thành công", HttpStatus.OK);
		}
		return new ResponseEntity<>("Không tìm thấy sản phẩm",HttpStatus.NOT_FOUND);
	}
}
