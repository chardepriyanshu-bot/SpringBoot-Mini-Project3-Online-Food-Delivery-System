package com.pc.service;

import java.util.List;

import com.pc.model.FoodOrder;

public interface IFoodOrderService {
	public String addOrder(FoodOrder foodOrder) throws Exception;
	public List<FoodOrder> viewOrders() throws Exception;
	public String deleteOrder(int orderId) throws Exception;
	public String updateOrder(FoodOrder foodOrder) throws Exception;
}
