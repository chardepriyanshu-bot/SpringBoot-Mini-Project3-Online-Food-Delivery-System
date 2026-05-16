package com.pc.FoodDao;

import java.util.List;

import com.pc.model.FoodOrder;

public interface IFoodDAO {

	public int placeOrder(FoodOrder foodOrder) throws Exception;
	public List<FoodOrder> getAllOrders() throws Exception;
	public int deleteOrder(int orderId) throws Exception;
	public int updateOrder(FoodOrder foodOrder) throws Exception;
}
