package com.re.bai02.controller;

import com.re.bai02.dto.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final List<Customer> customers = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // API 1: Dùng POST CHỈ để tạo mới
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        // Bỏ qua ID do client gửi (nếu có), tự động sinh ID mới
        customer.setId(nextId.getAndIncrement());
        customers.add(customer);
        return new ResponseEntity<>(customer, HttpStatus.CREATED); // Mã 201 Created
    }

    // API 2: Dùng PUT CHỈ để cập nhật bản ghi đã tồn tại (dựa vào ID trên URL)
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customerDetails) {
        Optional<Customer> existingCustomer = customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (existingCustomer.isPresent()) {
            Customer customerToUpdate = existingCustomer.get();
            // Cập nhật thông tin
            customerToUpdate.setName(customerDetails.getName());
            customerToUpdate.setEmail(customerDetails.getEmail());
            return new ResponseEntity<>(customerToUpdate, HttpStatus.OK); // Mã 200 OK
        } else {
            // Không tìm thấy khách hàng thì trả về 404, TUYỆT ĐỐI KHÔNG TẠO MỚI
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Mã 404 Not Found
        }
    }

    // API lấy thông tin khách hàng hiện có
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .map(c -> new ResponseEntity<>(c, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}