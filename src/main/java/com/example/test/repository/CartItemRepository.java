package com.example.test.repository;

import com.example.test.model.Cart;
import com.example.test.model.CartItem;
import com.example.test.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    @Query("SELECT i FROM CartItem i " +
            "WHERE i.product.id = ?1 " +
            "AND i.cart.id = ?2 ")
    CartItem findByProductIdAndCartId(Long productId, Long cartId);

    @Query("SELECT i FROM CartItem i " +
            "WHERE i.cart.id = ?1 " +
            "ORDER BY i.id DESC")
    List<CartItem> findCartItemForUser(Long cartId);

    void deleteByProductAndCart(Product product, Cart cart);
}
