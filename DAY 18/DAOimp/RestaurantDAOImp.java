package com.irfan.DAOimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.irfan.DAO.RestaurantDAO;
import com.irfan.exception.DAOException;
import com.irfan.model.Restaurant;
import com.irfan.utility.DBconnection;   // change to however your UserDAOImp1 gets its connection

public class RestaurantDAOImp implements RestaurantDAO {

	private static final String ADD_QUERY =
			"INSERT INTO `restaurants` (name, cuisineType, deliveryTime, address, "
			+ "adminUserId, rating, isActive, imagePath) VALUES (?,?,?,?,?,?,?,?)";

	private static final String GET_QUERY =
			"SELECT * FROM `restaurants` WHERE restaurantId = ?";

	private static final String UPDATE_QUERY =
			"UPDATE `restaurants` SET name = ?, cuisineType = ?, deliveryTime = ?, address = ?, "
			+ "adminUserId = ?, rating = ?, isActive = ?, imagePath = ? WHERE restaurantId = ?";

	private static final String DELETE_QUERY =
			"DELETE FROM `restaurants` WHERE restaurantId = ?";

	private static final String GET_ALL_QUERY =
			"SELECT * FROM `restaurants`";

	@Override
	public void addRestaurant(Restaurant restaurant) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection();
			     PreparedStatement ps = con.prepareStatement(ADD_QUERY)) {
				ps.setString(1, restaurant.getName());
				ps.setString(2, restaurant.getCuisineType());
				ps.setInt(3, restaurant.getDeliveryTime());
				ps.setString(4, restaurant.getAddress());
				ps.setInt(5, restaurant.getAdminUserId());
				ps.setDouble(6, restaurant.getRating());
				ps.setBoolean(7, restaurant.isActive());
				ps.setString(8, restaurant.getImagePath());
				ps.executeUpdate();
			}
		} catch (SQLException e) {
			throw DAOException.from("Database error in addRestaurant", e);
		}
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection();
			     PreparedStatement ps = con.prepareStatement(GET_QUERY)) {
				ps.setInt(1, restaurantId);
				try (ResultSet rs = ps.executeQuery()) {
					if (rs.next()) {
						return mapRestaurant(rs);
					}
				}
			}
			return null;   // not found
		} catch (SQLException e) {
			throw DAOException.from("Database error in getRestaurant", e);
		}
	}

	@Override
	public boolean updateRestaurant(Restaurant restaurant) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection();
			     PreparedStatement ps = con.prepareStatement(UPDATE_QUERY)) {
				ps.setString(1, restaurant.getName());
				ps.setString(2, restaurant.getCuisineType());
				ps.setInt(3, restaurant.getDeliveryTime());
				ps.setString(4, restaurant.getAddress());
				ps.setInt(5, restaurant.getAdminUserId());
				ps.setDouble(6, restaurant.getRating());
				ps.setBoolean(7, restaurant.isActive());
				ps.setString(8, restaurant.getImagePath());
				ps.setInt(9, restaurant.getRestaurantId());
				return ps.executeUpdate() > 0;
			}
		} catch (SQLException e) {
			throw DAOException.from("Database error in updateRestaurant", e);
		}
	}

	@Override
	public boolean deleteRestaurant(int restaurantId) throws DAOException {
		try {
			try (Connection con = DBconnection.getConnection();
			     PreparedStatement ps = con.prepareStatement(DELETE_QUERY)) {
				ps.setInt(1, restaurantId);
				return ps.executeUpdate() > 0;
			}
		} catch (SQLException e) {
			throw DAOException.from("Database error in deleteRestaurant", e);
		}
	}

	@Override
	public List<Restaurant> getAllRestaurant() throws DAOException {
		try {
			List<Restaurant> restaurants = new ArrayList<>();
			try (Connection con = DBconnection.getConnection();
			     PreparedStatement ps = con.prepareStatement(GET_ALL_QUERY);
			     ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					restaurants.add(mapRestaurant(rs));
				}
			}
			return restaurants;
		} catch (SQLException e) {
			throw DAOException.from("Database error in getAllRestaurant", e);
		}
	}

	// Converts the current row of the ResultSet into a Restaurant object
	private Restaurant mapRestaurant(ResultSet rs) throws SQLException {
		return new Restaurant(
				rs.getInt("restaurantId"),
				rs.getString("name"),
				rs.getString("cuisineType"),
				rs.getInt("deliveryTime"),
				rs.getString("address"),
				rs.getInt("adminUserId"),
				rs.getDouble("rating"),
				rs.getBoolean("isActive"),
				rs.getString("imagePath"));
	}
}