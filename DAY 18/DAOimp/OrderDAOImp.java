package com.irfan.DAOimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.irfan.DAO.OrderDAO;
import com.irfan.exception.DAOException;
import com.irfan.model.Order;
import com.irfan.model.OrderItem;
import com.irfan.utility.DBconnection;

public class OrderDAOImp implements OrderDAO {

	private static final String ADD_ORDER_QUERY =
			"INSERT INTO `orders` (userId, restaurantId, orderStatus, totalAmount, deliveryAddress) "
			+ "VALUES (?,?,?,?,?)";

	private static final String ADD_ITEM_QUERY =
			"INSERT INTO `order_items` (orderId, menuId, quantity, price) VALUES (?,?,?,?)";

	private static final String GET_QUERY =
			"SELECT * FROM `orders` WHERE orderId = ?";

	private static final String UPDATE_STATUS_QUERY =
			"UPDATE `orders` SET orderStatus = ? WHERE orderId = ?";

	private static final String DELETE_QUERY =
			"DELETE FROM `orders` WHERE orderId = ?";

	private static final String GET_ALL_QUERY =
			"SELECT * FROM `orders` ORDER BY orderId";

	private static final String GET_BY_USER_QUERY =
			"SELECT * FROM `orders` WHERE userId = ? ORDER BY orderId";

	@Override
	public int placeOrder(Order order, List<OrderItem> items) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection()) {
				con.setAutoCommit(false);        // start a transaction
				try {
					int orderId;
					try (PreparedStatement ps = con.prepareStatement(ADD_ORDER_QUERY, Statement.RETURN_GENERATED_KEYS)) {
						ps.setInt(1, order.getUserId());
						ps.setInt(2, order.getRestaurantId());
						ps.setString(3, order.getOrderStatus());
						ps.setDouble(4, order.getTotalAmount());
						ps.setString(5, order.getDeliveryAddress());
						ps.executeUpdate();
						try (ResultSet keys = ps.getGeneratedKeys()) {
							keys.next();
							orderId = keys.getInt(1);
						}
					}
					try (PreparedStatement ps = con.prepareStatement(ADD_ITEM_QUERY)) {
						for (OrderItem item : items) {
							ps.setInt(1, orderId);
							ps.setInt(2, item.getMenuId());
							ps.setInt(3, item.getQuantity());
							ps.setDouble(4, item.getPrice());
							ps.addBatch();
						}
						ps.executeBatch();
					}
					con.commit();                // everything saved
					return orderId;
				} catch (SQLException e) {
					con.rollback();              // something failed: save nothing
					throw e;
				}
			}
		} catch (SQLException e) {
			throw DAOException.from("Database error in placeOrder", e);
		}
	}

	@Override
	public Order getOrder(int orderId) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(GET_QUERY)) {
				ps.setInt(1, orderId);
				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) {
						return mapOrder(rs);
					}
				}
			}
			return null;   // not found
		} catch (SQLException e) {
			throw DAOException.from("Database error in getOrder", e);
		}
	}

	@Override
	public boolean updateOrderStatus(int orderId, String newStatus) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(UPDATE_STATUS_QUERY)) {
				ps.setString(1, newStatus);
				ps.setInt(2, orderId);
				return ps.executeUpdate() > 0;
			}
		} catch (SQLException e) {
			throw DAOException.from("Database error in updateOrderStatus", e);
		}
	}

	@Override
	public boolean deleteOrder(int orderId) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(DELETE_QUERY)) {
				ps.setInt(1, orderId);
				return ps.executeUpdate() > 0;     // its order_items are deleted by ON DELETE CASCADE
			}
		} catch (SQLException e) {
			throw DAOException.from("Database error in deleteOrder", e);
		}
	}

	@Override
	public List<Order> getAllOrders() throws DAOException {
		try {
			List<Order> orders = new ArrayList<>();
			try (Connection con = DBconnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(GET_ALL_QUERY);
				 ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					orders.add(mapOrder(rs));
				}
			}
			return orders;
		} catch (SQLException e) {
			throw DAOException.from("Database error in getAllOrders", e);
		}
	}

	@Override
	public List<Order> getOrdersByUser(int userId) throws DAOException {
		try {
			List<Order> orders = new ArrayList<>();
			try (Connection con = DBconnection.getConnection();
				 PreparedStatement ps = con.prepareStatement(GET_BY_USER_QUERY)) {
				ps.setInt(1, userId);
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						orders.add(mapOrder(rs));
					}
				}
			}
			return orders;
		} catch (SQLException e) {
			throw DAOException.from("Database error in getOrdersByUser", e);
		}
	}

	// Converts the current row of the ResultSet into an Order object
	private Order mapOrder(ResultSet rs) throws SQLException {
		return new Order(
				rs.getInt("orderId"),
				rs.getInt("userId"),
				rs.getInt("restaurantId"),
				rs.getString("orderStatus"),
				rs.getDouble("totalAmount"),
				rs.getString("deliveryAddress"),
				rs.getTimestamp("orderDate"));
	}
}
