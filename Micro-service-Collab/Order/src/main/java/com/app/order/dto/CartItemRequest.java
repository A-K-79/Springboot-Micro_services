package com.app.order.dto;

// import com.app.order.model.Product;
// import com.app.order.model.Student;

import lombok.Data;

@Data
public class CartItemRequest {
    // private Student student;
    // private Product product;

    private Integer studentId; // student-id : maps to student
    private Integer productId; // product-id : maps to product
    private Integer quantity;

}
