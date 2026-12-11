package com.irfan.DAO;

import java.util.List;

import com.irfan.exception.DAOException;
import com.irfan.model.Order;
import com.irfan.model.OrderItem;

public interface OrderDAO {

	// Saves the order AND all its items together. Either everything is saved or nothing is.
	// Returns the new orderId.
	int placeOrder(Order order, List<OrderItem> items) throws DAOException;

	Order getOrder(int orderId) throws DAOException;

	boolean updateOrderStatus(int orderId, String newStatus) throws DAOException;

	boolean deleteOrder(int orderId) throws DAOException;

	List<Order> getAllOrders() throws DAOException;

	// All orders of one customer
	List<Order> getOrdersByUser(int userId) throws DAOException;
}
