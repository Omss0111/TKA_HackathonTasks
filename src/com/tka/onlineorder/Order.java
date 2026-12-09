package com.tka.onlineorder;

public class Order {
	int OrderId;
	String orderDate;
	double totalAmount;
	
	public Order() {
		// TODO Auto-generated constructor stub
	}
	
	public Order(int OrderId, String orderDate, double totalAmount) {
		this.OrderId = OrderId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
	}
	
	public void display() {
		System.out.println("****Order details****");
		System.out.println("Order Id : " +  OrderId);
		System.out.println("Order Date : " +  orderDate);
		System.out.println("Total Amount : " +  totalAmount);

		
	}
}
