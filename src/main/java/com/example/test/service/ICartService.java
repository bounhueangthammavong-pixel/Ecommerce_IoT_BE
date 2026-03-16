package com.example.test.service;

import com.example.test.dto.request.CartItemRequest;
import com.example.test.model.Cart;

public interface ICartService {
    public Cart getMyCart(String username);

    public Cart addProductToCart(CartItemRequest request, String username);

    public Cart updateProductQuantityInCart(CartItemRequest request, String username, Long cartId);

    public String deleteProductFromCart(Long productId, String username);
}
