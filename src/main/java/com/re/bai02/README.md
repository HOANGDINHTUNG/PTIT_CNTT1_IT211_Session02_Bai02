# Phần 1 - Phân tích logic

## 1. Sự khác biệt cơ bản giữa HTTP POST và HTTP PUT

### HTTP POST (Tạo mới)

- Mục đích: Thường được sử dụng để tạo ra một tài nguyên (resource) mới. Máy chủ (server) sẽ tự quyết định URI (địa chỉ) của tài nguyên vừa được tạo (ví dụ: tự động sinh ID).

- Tính Idempotent (Không có): POST không mang tính idempotent. Nghĩa là, nếu bạn gửi cùng một yêu cầu POST nhiều lần, máy chủ sẽ tạo ra nhiều bản ghi khác nhau.

---

### HTTP PUT (Cập nhật/Thay thế)

- Mục đích: Được sử dụng để cập nhật một tài nguyên đã tồn tại ở một URI cụ thể (ví dụ: `/api/customers/1`). Nó sẽ thay thế hoàn toàn dữ liệu hiện tại bằng dữ liệu mới gửi lên.

- Tính Idempotent (Có): PUT mang tính idempotent. Cho dù bạn gửi một yêu cầu PUT 1 lần hay 100 lần với cùng một dữ liệu, trạng thái của tài nguyên trên máy chủ vẫn chỉ thay đổi đúng một lần duy nhất, không tạo ra các bản sao hay lỗi thừa dữ liệu.

---

## 2. Tại sao đoạn mã cũ lại dẫn đến lỗi trùng lặp?

Đoạn mã hiện tại gộp chung cả logic tạo mới và cập nhật vào một phương thức `@PostMapping`. Lỗi cốt lõi nằm ở khối lệnh `else` cuối cùng:

```java
// Nếu ID có nhưng không tìm thấy, lại tạo mới!
customers.add(customer); 
return new ResponseEntity<>(customer, HttpStatus.CREATED);