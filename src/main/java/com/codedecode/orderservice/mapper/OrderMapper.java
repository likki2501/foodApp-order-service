package com.codedecode.orderservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.codedecode.orderservice.dto.OrderDTO;
import com.codedecode.orderservice.entity.Order;

@Mapper
public interface OrderMapper {

	OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);
	
	OrderDTO mapOrderToOrderDTO(Order order);
	Order mapOrderDTOToOrder(OrderDTO orderDTO);
}
