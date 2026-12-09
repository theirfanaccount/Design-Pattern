package com.irfan.DAO;

import java.sql.SQLException;
import java.util.List;

import com.irfan.model.Menu;

public interface MenuDAO {

	void addMenu(Menu menu) throws SQLException;

	Menu getMenu(int menuId) throws SQLException;

	boolean updateMenu(Menu menu) throws SQLException;

	boolean deleteMenu(int menuId) throws SQLException;

	List<Menu> getAllMenu() throws SQLException;

	// All items of one restaurant (what a customer sees when they open a restaurant)
	List<Menu> getMenuByRestaurant(int restaurantId) throws SQLException;
}