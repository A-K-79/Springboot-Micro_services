package com.app.order.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.order.model.CartItem;
//import com.app.order.model.Product;
//import com.app.order.model.Student;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Integer> { // repository class for CartItem entity, 
    // it is possible to perform query using JPQL, but different approach is possible
    public CartItem findByStudentAndProduct(Integer studentId, Integer productId); // function to find cart item by student ID and product ID, to check if the item is already in the cart before adding it again, if it is already in the cart, we can update the quantity instead of adding a new cart item
    public void deleteByStudentIdAndProductId(Integer studentId, Integer productId); // function to delete cart item by student ID and product ID, to remove an item from the cart
    List<CartItem> findByStudentId(Integer studentId); // function to find all cart items by student ID, to get all items in the cart for a specific student
    void deleteByStudentId(Integer studentId); // function to delete all cart items by student ID, to clear the cart for a specific student
}
