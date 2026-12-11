package com.irfan.DAO;

import java.util.List;

import com.irfan.exception.DAOException;
import com.irfan.model.Restaurant;

public interface RestaurantDAO {

	void addRestaurant(Restaurant restaurant) throws DAOException;

	Restaurant getRestaurant(int restaurantId) throws DAOException;

	boolean updateRestaurant(Restaurant restaurant) throws DAOException;

	boolean deleteRestaurant(int restaurantId) throws DAOException;

	List<Restaurant> getAllRestaurant() throws DAOException;
}