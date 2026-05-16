package com.pc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pc.FoodDao.IFoodDAO;
import com.pc.model.FoodOrder;

@Service("foodOrderService")
public class FoodOrderServiceImpl implements IFoodOrderService{

	@Autowired
	private IFoodDAO doa;
	
	@Override
	public String addOrder(FoodOrder foodOrder) throws Exception {
		if(totalAmountCal(foodOrder.getTotalAmount())==0.0)  throw new IllegalArgumentException("Quantity must not zero"); 
		else {
			int resultMsg=doa.placeOrder(foodOrder);
			return resultMsg==0 ?"Food Order is not placed":"Order Placed.";
		}
	}

	@Override
	public List<FoodOrder> viewOrders() throws Exception {
		return doa.getAllOrders();
	}

	@Override
	public String deleteOrder(int orderId) throws Exception {
		int resultMsg=doa.deleteOrder(orderId);
		return resultMsg==0?"Order Not Deleted.":"Order Deleted.";
	}

	@Override
	public String updateOrder(FoodOrder foodOrder) throws Exception {
		int resultMsg=doa.updateOrder(foodOrder);
		return resultMsg==0?"Not Update":"Order Updated.";
	}
	
	public double totalAmountCal(double totalAmount) {
		//if(totalAmount==0.0) throw new IllegalArgumentException("Quantity must not zero");
		if(totalAmount>1000) return totalAmount*0.1;
		else return totalAmount;
	}

}
