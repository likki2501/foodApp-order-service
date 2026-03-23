package com.codedecode.orderservice.dto;

import java.util.List;
import java.util.stream.Collectors;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTOFromFE {
	private List<FoodItemDTO> foodItemsList;
	private Integer userId;
	private Restaurant restaurant;
	
	@Override
	public String toString() {
	    String itemsStr = (foodItemsList == null || foodItemsList.isEmpty())
	        ? "No items"
	        : foodItemsList.stream()
	            .map(item -> {
	                int quantity = item.getQuantity() != null ? item.getQuantity() : 0;
	                double price = item.getPrice() != null ? item.getPrice().doubleValue() : 0.0;
	                return item.getItemName() + " x " + quantity + " = ₹" + (quantity * price);
	            })
	            .collect(Collectors.joining(", "));

	    String restaurantStr = (restaurant == null) ? "No restaurant" : restaurant.getName();

	    double total = (foodItemsList == null) ? 0 : foodItemsList.stream()
	                    .mapToDouble(item -> {
	                        int quantity = item.getQuantity() != null ? item.getQuantity() : 0;
	                        double price = item.getPrice() != null ? item.getPrice().doubleValue() : 0.0;
	                        return quantity * price;
	                    })
	                    .sum();

	    return "OrderDTOFromFE { userId: " + userId +
	           ", restaurant: " + restaurantStr +
	           ", items: [" + itemsStr + "], total: ₹" + total + " }";
	}
}
