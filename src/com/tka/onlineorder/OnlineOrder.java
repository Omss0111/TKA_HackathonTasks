package com.tka.onlineorder;

public class OnlineOrder extends Order {
	String shippingAddress;

	public OnlineOrder() {
		// TODO Auto-generated constructor stub
	}

	public OnlineOrder(int OrderId, String orderDate, double totalAmount, String shippingAddress) {
		super(OrderId, orderDate, totalAmount);
		this.shippingAddress = shippingAddress;
	}

	

	@Override
	public void display() {
		super.display();
		System.out.println("Shipping Address : " + shippingAddress);
	}

}
