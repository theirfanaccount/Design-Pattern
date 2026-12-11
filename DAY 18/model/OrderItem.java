package com.irfan.model;

// POJO class (table: order_items). One row = one menu item inside one order.
public class OrderItem {
	private int orderItemId;
	private int orderId;
	private int menuId;
	private int quantity;
	private double price;      // price of ONE item at the time of ordering

	public OrderItem() {
	}

	// For a new item (orderId is filled in when the order is saved)
	public OrderItem(int menuId, int quantity, double price) {
		this.menuId = menuId;
		this.quantity = quantity;
		this.price = price;
	}

	// Full constructor (for reading a row from the database)
	public OrderItem(int orderItemId, int orderId, int menuId, int quantity, double price) {
		this(menuId, quantity, price);
		this.orderItemId = orderItemId;
		this.orderId = orderId;
	}

	public int getOrderItemId() { return orderItemId; }
	public void setOrderItemId(int orderItemId) { this.orderItemId = orderItemId; }
	public int getOrderId() { return orderId; }
	public void setOrderId(int orderId) { this.orderId = orderId; }
	public int getMenuId() { return menuId; }
	public void setMenuId(int menuId) { this.menuId = menuId; }
	public int getQuantity() { return quantity; }
	public void setQuantity(int quantity) { this.quantity = quantity; }
	public double getPrice() { return price; }
	public void setPrice(double price) { this.price = price; }

	@Override
	public String toString() {
		return "OrderItem [orderItemId=" + orderItemId + ", orderId=" + orderId + ", menuId=" + menuId
				+ ", quantity=" + quantity + ", price=" + price + "]";
	}
}
