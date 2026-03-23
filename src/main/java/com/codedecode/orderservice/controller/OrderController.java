package com.codedecode.orderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codedecode.orderservice.dto.OrderDTO;
import com.codedecode.orderservice.dto.OrderDTOFromFE;
import com.codedecode.orderservice.service.OrderService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/order")
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@PostMapping("/saveOrder")
	public ResponseEntity<OrderDTO> saveOrder(@RequestBody OrderDTOFromFE orderDetails){
		System.out.println(orderDetails.toString());
		OrderDTO orderSavedInDB = orderService.saveOrderInDb(orderDetails);
		return new ResponseEntity<>(orderSavedInDB,HttpStatus.CREATED);
	}
}
