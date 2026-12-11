package com.irfan.model;

import java.sql.Timestamp;

// POJO class (table: orders)
public class Order {
	private int orderId;
	private int userId;            // the customer who placed the order
	private int restaurantId;      // the restaurant the order is from
	private String orderStatus;    // PLACED, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED
	private double totalAmount;
	private String deliveryAddress;
	private Timestamp orderDate;

	public Order() {
	}

	// For a new order (id and date are created by the database, status starts as PLACED)
	public Order(int userId, int restaurantId, String deliveryAddress, double totalAmount) {
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.deliveryAddress = deliveryAddress;
		this.totalAmount = totalAmount;
		this.orderStatus = "PLACED";
	}

	// Full constructor (for reading a row from the database)
	public Order(int orderId, int userId, int restaurantId, String orderStatus, double totalAmount,
			String deliveryAddress, Timestamp orderDate) {
		this(userId, restaurantId, deliveryAddress, totalAmount);
		this.orderId = orderId;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
	}

	public int getOrderId() { return orderId; }
	public void setOrderId(int orderId) { this.orderId = orderId; }
	public int getUserId() { return userId; }
	public void setUserId(int userId) { this.userId = userId; }
	public int getRestaurantId() { return restaurantId; }
	public void setRestaurantId(int restaurantId) { this.restaurantId = restaurantId; }
	public String getOrderStatus() { return orderStatus; }
	public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
	public double getTotalAmount() { return totalAmount; }
	public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
	public String getDeliveryAddress() { return deliveryAddress; }
	public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
	public Timestamp getOrderDate() { return orderDate; }
	public void setOrderDate(Timestamp orderDate) { this.orderDate = orderDate; }

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId
				+ ", orderStatus=" + orderStatus + ", totalAmount=" + totalAmount
				+ ", deliveryAddress=" + deliveryAddress + ", orderDate=" + orderDate + "]";
	}
}
