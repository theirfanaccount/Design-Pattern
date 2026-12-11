package com.irfan.DAO;

import java.util.List;

import com.irfan.exception.DAOException;
import com.irfan.model.Menu;

public interface MenuDAO {

	void addMenu(Menu menu) throws DAOException;

	Menu getMenu(int menuId) throws DAOException;

	boolean updateMenu(Menu menu) throws DAOException;

	boolean deleteMenu(int menuId) throws DAOException;

	List<Menu> getAllMenu() throws DAOException;

	// All items of one restaurant (what a customer sees when they open a restaurant)
	List<Menu> getMenuByRestaurant(int restaurantId) throws DAOException;
}