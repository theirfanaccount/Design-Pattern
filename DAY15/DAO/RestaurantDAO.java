package com.irfan.DAO;

import java.sql.SQLException;
import java.util.List;

import com.irfan.model.Restaurant;

public interface RestaurantDAO {

	void addRestaurant(Restaurant restaurant) throws SQLException;

	Restaurant getRestaurant(int restaurantId) throws SQLException;

	boolean updateRestaurant(Restaurant restaurant) throws SQLException;

	boolean deleteRestaurant(int restaurantId) throws SQLException;

	List<Restaurant> getAllRestaurant() throws SQLException;
}