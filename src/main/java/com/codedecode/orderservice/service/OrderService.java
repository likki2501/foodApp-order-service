package com.codedecode.orderservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.codedecode.orderservice.dto.OrderDTO;
import com.codedecode.orderservice.dto.OrderDTOFromFE;
import com.codedecode.orderservice.dto.UserDTO;
import com.codedecode.orderservice.entity.Order;
import com.codedecode.orderservice.mapper.OrderMapper;
import com.codedecode.orderservice.repo.OrderRepo;

@Service
public class OrderService {
	@Autowired
	private OrderRepo orderRepo;
	
	@Autowired
	private SequenceGenerator sequenceGenerator;
	
	@Autowired 
	RestTemplate restTemplate;

	public OrderDTO saveOrderInDb(OrderDTOFromFE orderDetails) {
		Integer newOrderID = sequenceGenerator.generateNextOrderId();
		UserDTO userDTO = fetchUserDetailsFromUserId(orderDetails.getUserId());
		Order orderToBeSaved = new Order(newOrderID,orderDetails.getFoodItemsList(),orderDetails.getRestaurant(),userDTO);
		orderRepo.save(orderToBeSaved);
		return OrderMapper.INSTANCE.mapOrderToOrderDTO(orderToBeSaved);
	}

	private UserDTO fetchUserDetailsFromUserId(Integer userId) {
		return restTemplate.getForObject("http://USER-SERVICE/user/fetchUserById/"+userId, UserDTO.class);
	}
}
