package com.example.test.mapper;

import com.example.test.dto.request.CartItemRequest;
import com.example.test.model.CartItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartItemMapper {
    
    CartItem toCartItem(CartItemRequest request);
}
