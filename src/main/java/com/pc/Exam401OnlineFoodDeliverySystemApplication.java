package com.pc;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.pc.controller.FoodOrderController;
import com.pc.model.FoodOrder;

@SpringBootApplication
public class Exam401OnlineFoodDeliverySystemApplication {

	public static void main(String[] args) {
		ApplicationContext ctxt=SpringApplication.run(Exam401OnlineFoodDeliverySystemApplication.class, args);
		FoodOrderController ctrl=ctxt.getBean(FoodOrderController.class);
		 Scanner sc=new Scanner(System.in);
		try {
			/*
			  --------------- Order Insertion ------------- */
			
			 System.out.println("Enter customerName:");
			 String customerName=sc.nextLine();
			 System.out.println("Enter Item Name: ");
			 String itemName=sc.nextLine();
			 System.out.println("Enter Quantity: ");
			 int quantity=Integer.parseInt(sc.nextLine());
			 System.out.println("Enter Price");
			 double price=Double.parseDouble(sc.nextLine());
			 double totalPrice=price*quantity;
			 FoodOrder f=new FoodOrder();
			 f.setCustomerName(customerName);
			 f.setItemName(itemName);
			 f.setPrice(price);
			 f.setQuantity(quantity);
			 f.setTotalAmount(totalPrice);
			 System.out.println(ctrl.addOrder(f));
			
			/*
			 * ---------------- View Order ------------------------
			ctrl.viewAllOrders();
			
			/* -------------- Update Order -------------------------
			 System.out.println("Enter orderId");
			 int orderId=Integer.parseInt(sc.nextLine());
			 System.out.println("Enter customerName:");
			 String customerName=sc.nextLine();
			 System.out.println("Enter Item Name: ");
			 String itemName=sc.nextLine();
			 System.out.println("Enter Quantity: ");
			 int quantity=Integer.parseInt(sc.nextLine());
			 System.out.println("Enter Price");
			 double price=Double.parseDouble(sc.nextLine());
			 double totalPrice=price*quantity;
			 FoodOrder f=new FoodOrder();
			 f.setOrderId(orderId);
			 f.setCustomerName(customerName);
			 f.setItemName(itemName);
			 f.setPrice(price);
			 f.setQuantity(quantity);
			 f.setTotalAmount(totalPrice);
			 System.out.println(ctrl.updateOrder(f));
			 */
			/*
			 ------------------ Delete Order -----------------------
		
			 System.out.println("Enter orderId");
			 int orderId=Integer.parseInt(sc.nextLine());
			 System.out.println(ctrl.deleteOrder(orderId));
			 	 */
			 sc.close();
		}catch(Exception  e) {
			e.printStackTrace();
		}
	}

}
