package com.pc.model;

import lombok.Data;

@Data
public class FoodOrder {
	private int orderId;
	private String customerName;
	private String itemName;
	private int quantity;
	private double price;
	private double totalAmount;
}
