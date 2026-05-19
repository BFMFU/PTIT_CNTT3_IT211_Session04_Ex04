Có ít nhất 2 lỗi trong đoạn code sau:

@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }
1. Sai HTTP Method
   Lỗi

Đang dùng:

@PostMapping

trong khi method lại là:

updateProduct()

POST thường dùng để tạo mới dữ liệu.

Cập nhật dữ liệu nên dùng:

@PutMapping → cập nhật toàn bộ
hoặc @PatchMapping → cập nhật một phần
2. Thiếu ResponseEntity

Method trả trực tiếp Product nên khó kiểm soát:

status code
lỗi 404
thông báo lỗi

Nên dùng:

ResponseEntity<Product>

Ví dụ:

return ResponseEntity.ok(updatedProduct);