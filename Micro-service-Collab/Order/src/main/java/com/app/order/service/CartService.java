package com.app.order.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.app.order.dto.CartItemRequest;
import com.app.order.model.CartItem;
import com.app.order.repository.CartItemRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {
    // private final ProductRepository productRepository;
    // private final StudentRepository studentRepository; 
    private final CartItemRepository cartItemRepository;

    public boolean addToCart(Integer studentId, CartItemRequest request) {
        // Optional<Product> productOpt = productRepository.findById(request.getProduct().getId());
        // if (productOpt.isEmpty()) { // Check if the product exists in the database
        //     return false; // Product not found
        // }
        // Product product = productOpt.get(); // if product exists

        // Integer requestedQuantity = request.getQuantity();
        // Integer availableStock = product.getStockQuantity();

        // if(availableStock < requestedQuantity){ //Check if the required amount is available
        //     return false; // Not enough stock available
        // }

        // Optional<Student> studentOpt = studentRepository.findById(studentId);
        // if (studentOpt.isEmpty()) { // Check if the student exists in the database
        //     return false; // Student not found
        // }

        // Student student = studentOpt.get(); // if student exists
        CartItem existingCartItem = cartItemRepository.findByStudentAndProduct(studentId, request.getProductId()); // Check if the student already has this product in their cart
        if(existingCartItem==null){
            CartItem cartItem = new CartItem();
            cartItem.setStudentId(studentId);
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());

            // Calculate the price based on the quantity and the product price (BigDecimal convertion is necessary to make both operaands the same type)
            cartItem.setPrice( BigDecimal.valueOf(1000.00) );

            cartItemRepository.save(cartItem);
        }else{
            // if the student already has this product in their cart, we can update the quantity instead of adding a new cart item
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity()); 

            // Update the price based on the new quantity (BigDecimal convertion is necessary to make both operaands the same type)
            // existingCartItem.setPrice( BigDecimal.valueOf(existingCartItem.getQuantity()).multiply(request.getPrice()) ); 

            existingCartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(existingCartItem);
        }

        return true; // Successfully added to cart
    }

    @Transactional
    public boolean deleteItemFromCart(Integer studentId, Integer productId) {
        // Optional<Student> studentOpt = studentRepository.findById(studentId);
        // Optional<Product> productOpt = productRepository.findById(productId);
        CartItem cartItem = cartItemRepository.findByStudentAndProduct(studentId, productId);
         if (cartItem == null) { // Check if the cart item exists in the database
            return false; // Cart item not found
        }

         cartItemRepository.deleteByStudentIdAndProductId(studentId, productId);
        // if (productOpt.isEmpty() || studentOpt.isEmpty()) { // Check if the product exists in the database
        //     return false; // Product not found
        // }

        // Student student = studentOpt.get();
        // Product product = productOpt.get();

        // CartItem existingCartItem = cartItemRepository.findByStudentAndProduct(student, product);
        // if (existingCartItem == null) {
        //     return false; // Cart item not found
        // }

        // cartItemRepository.deleteByStudentIdAndProductId(student, product);
        return true; // Successfully removed from cart
    }

    public List<CartItem> getCartItems(Integer studentId) {
        //  Optional<Student> studentOpt = studentRepository.findById(studentId);
        // if (studentOpt.isEmpty()) { // Check if the student exists in the database
        //     return List.of(); // Student not found, return empty list
        // }

        // Student student = studentOpt.get();
        return cartItemRepository.findByStudentId(studentId);
    }
    
    @Transactional
    public void clearCart(Integer studentId) {
        // Optional<Student> studentOpt = studentRepository.findById(studentId);
        // if (studentOpt.isEmpty()) { // Check if the student exists in the database
        //     return; // Student not found, do nothing
        // }

        // Student student = studentOpt.get();
        cartItemRepository.deleteByStudentId(studentId);
    }

}
