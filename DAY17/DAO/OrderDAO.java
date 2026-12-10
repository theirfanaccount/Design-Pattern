package com.irfan.DAO;

import java.sql.SQLException;
import java.util.List;

import com.irfan.model.Order;
import com.irfan.model.OrderItem;

public interface OrderDAO {

	// Saves the order AND all its items together. Either everything is saved or nothing is.
	// Returns the new orderId.
	int placeOrder(Order order, List<OrderItem> items) throws SQLException;

	Order getOrder(int orderId) throws SQLException;

	boolean updateOrderStatus(int orderId, String newStatus) throws SQLException;

	boolean deleteOrder(int orderId) throws SQLException;

	List<Order> getAllOrders() throws SQLException;

	// All orders of one customer
	List<Order> getOrdersByUser(int userId) throws SQLException;
}
