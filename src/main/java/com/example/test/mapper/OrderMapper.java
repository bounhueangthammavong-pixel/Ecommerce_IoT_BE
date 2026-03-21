package com.example.test.mapper;

import com.example.test.dto.request.OrderRequest;
import com.example.test.dto.response.OrderResponse;
import com.example.test.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order toOrder(OrderRequest request);

    @Mapping(target = "fullName", source = "user.fullName")
    @Mapping(target = "orderStatus", source = "orderStatus.statusName")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "orderDetail", ignore = true)
    OrderResponse toOrderResponse(Order order);
}
