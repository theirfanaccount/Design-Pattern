package com.irfan.DAO;

import java.util.List;

import com.irfan.exception.DAOException;
import com.irfan.model.OrderItem;

// Order items are created together with their order (OrderDAO.placeOrder),
// so this DAO only reads them.
public interface OrderItemDAO {

	OrderItem getOrderItem(int orderItemId) throws DAOException;

	// All items inside one order
	List<OrderItem> getItemsByOrder(int orderId) throws DAOException;
}
