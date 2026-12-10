package com.irfan.DAO;

import java.sql.SQLException;
import java.util.List;

import com.irfan.model.OrderItem;

// Order items are created together with their order (OrderDAO.placeOrder),
// so this DAO only reads them.
public interface OrderItemDAO {

	OrderItem getOrderItem(int orderItemId) throws SQLException;

	// All items inside one order
	List<OrderItem> getItemsByOrder(int orderId) throws SQLException;
}
