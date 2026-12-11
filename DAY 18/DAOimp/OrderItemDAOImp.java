package com.irfan.DAOimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.irfan.DAO.OrderItemDAO;
import com.irfan.exception.DAOException;
import com.irfan.model.OrderItem;
import com.irfan.utility.DBconnection;

public class OrderItemDAOImp implements OrderItemDAO {

	private static final String GET_QUERY =
			"SELECT * FROM `order_items` WHERE orderItemId = ?";

	private static final String GET_BY_ORDER_QUERY =
			"SELECT * FROM `order_items` WHERE orderId = ? ORDER BY orderItemId";

	@Override
	public OrderItem getOrderItem(int orderItemId) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(GET_QUERY)) {
				ps.setInt(1, orderItemId);
				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) {
						return mapItem(rs);
					}
				}
			}
			return null;   // not found
		} catch (SQLException e) {
			throw DAOException.from("Database error in getOrderItem", e);
		}
	}

	@Override
	public List<OrderItem> getItemsByOrder(int orderId) throws DAOException {
		try {
			List<OrderItem> items = new ArrayList<>();
			try (Connection con = DBconnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(GET_BY_ORDER_QUERY)) {
				ps.setInt(1, orderId);
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						items.add(mapItem(rs));
					}
				}
			}
			return items;
		} catch (SQLException e) {
			throw DAOException.from("Database error in getItemsByOrder", e);
		}
	}

	// Converts the current row of the ResultSet into an OrderItem object
	private OrderItem mapItem(ResultSet rs) throws SQLException {
		return new OrderItem(
				rs.getInt("orderItemId"),
				rs.getInt("orderId"),
				rs.getInt("menuId"),
				rs.getInt("quantity"),
				rs.getDouble("price"));
	}
}
