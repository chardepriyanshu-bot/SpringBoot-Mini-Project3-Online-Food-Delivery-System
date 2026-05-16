package com.pc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.pc.model.FoodOrder;
import com.pc.service.IFoodOrderService;

@Controller("foodOrderController")
public class FoodOrderController {

	@Autowired
	private IFoodOrderService service;
	
	public String addOrder(FoodOrder o) throws Exception {
		return service.addOrder(o);
	}
	
	public void viewAllOrders() throws Exception {
		List<FoodOrder> list=service.viewOrders();
		list.forEach(s->System.out.println(s));
	}
	
	public String updateOrder(FoodOrder o) throws Exception {
		return service.updateOrder(o);
	}
	public String deleteOrder(int orderId) throws Exception {
		return service.deleteOrder(orderId);
	}
	
	
}
