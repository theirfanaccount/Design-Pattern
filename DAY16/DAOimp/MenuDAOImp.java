package com.irfan.DAOimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.irfan.DAO.MenuDAO;
import com.irfan.model.Menu;
import com.irfan.utility.DBconnection;

public class MenuDAOImp implements MenuDAO {

	private static final String ADD_QUERY =
			"INSERT INTO `menu` (restaurantId, itemName, description, price, isAvailable, imagePath) "
			+ "VALUES (?,?,?,?,?,?)";

	private static final String GET_QUERY =
			"SELECT * FROM `menu` WHERE menuId = ?";

	private static final String UPDATE_QUERY =
			"UPDATE `menu` SET restaurantId = ?, itemName = ?, description = ?, price = ?, "
			+ "isAvailable = ?, imagePath = ? WHERE menuId = ?";

	private static final String DELETE_QUERY =
			"DELETE FROM `menu` WHERE menuId = ?";

	private static final String GET_ALL_QUERY =
			"SELECT * FROM `menu`";

	private static final String GET_BY_RESTAURANT_QUERY =
			"SELECT * FROM `menu` WHERE restaurantId = ?";

	@Override
	public void addMenu(Menu menu) throws SQLException {
		try (Connection con = DBconnection.getConnection();
		     PreparedStatement ps = con.prepareStatement(ADD_QUERY)) {
			ps.setInt(1, menu.getRestaurantId());
			ps.setString(2, menu.getItemName());
			ps.setString(3, menu.getDescription());
			ps.setDouble(4, menu.getPrice());
			ps.setBoolean(5, menu.isAvailable());
			ps.setString(6, menu.getImagePath());
			ps.executeUpdate();
		}
	}

	@Override
	public Menu getMenu(int menuId) throws SQLException {
		try (Connection con = DBconnection.getConnection();
		     PreparedStatement ps = con.prepareStatement(GET_QUERY)) {
			ps.setInt(1, menuId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapMenu(rs);
				}
			}
		}
		return null;   // not found
	}

	@Override
	public boolean updateMenu(Menu menu) throws SQLException {
		try (Connection con = DBconnection.getConnection();
		     PreparedStatement ps = con.prepareStatement(UPDATE_QUERY)) {
			ps.setInt(1, menu.getRestaurantId());
			ps.setString(2, menu.getItemName());
			ps.setString(3, menu.getDescription());
			ps.setDouble(4, menu.getPrice());
			ps.setBoolean(5, menu.isAvailable());
			ps.setString(6, menu.getImagePath());
			ps.setInt(7, menu.getMenuId());
			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public boolean deleteMenu(int menuId) throws SQLException {
		try (Connection con = DBconnection.getConnection();
		     PreparedStatement ps = con.prepareStatement(DELETE_QUERY)) {
			ps.setInt(1, menuId);
			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public List<Menu> getAllMenu() throws SQLException {
		List<Menu> items = new ArrayList<>();
		try (Connection con = DBconnection.getConnection();
		     PreparedStatement ps = con.prepareStatement(GET_ALL_QUERY);
		     ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				items.add(mapMenu(rs));
			}
		}
		return items;
	}

	@Override
	public List<Menu> getMenuByRestaurant(int restaurantId) throws SQLException {
		List<Menu> items = new ArrayList<>();
		try (Connection con = DBconnection.getConnection();
		     PreparedStatement ps = con.prepareStatement(GET_BY_RESTAURANT_QUERY)) {
			ps.setInt(1, restaurantId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					items.add(mapMenu(rs));
				}
			}
		}
		return items;
	}

	// Converts the current row of the ResultSet into a Menu object
	private Menu mapMenu(ResultSet rs) throws SQLException {
		return new Menu(
				rs.getInt("menuId"),
				rs.getInt("restaurantId"),
				rs.getString("itemName"),
				rs.getString("description"),
				rs.getDouble("price"),
				rs.getBoolean("isAvailable"),
				rs.getString("imagePath"));
	}
}