package com.irfan.DAOimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.irfan.DAO.UserDAO;
import com.irfan.exception.DAOException;
import com.irfan.model.User;
import com.irfan.utility.DBconnection;

public class UserDAOImp1 implements UserDAO {

	private static final String ADD_QUERY =
			"INSERT INTO `users` (username, password, email, address, role, createdDate, lastLoginDate) "
			+ "VALUES (?,?,?,?,?,?,?)";

	private static final String GET_QUERY =
			"SELECT * FROM `users` WHERE userId = ?";

	private static final String UPDATE_QUERY =
			"UPDATE `users` SET email = ?, address = ?, role = ? WHERE userId = ?";

	private static final String UPDATE_PASSWORD_QUERY =
			"UPDATE `users` SET password = ? WHERE userId = ?";

	private static final String UPDATE_LAST_LOGIN_QUERY =
			"UPDATE `users` SET lastLoginDate = ? WHERE userId = ?";

	private static final String DELETE_QUERY =
			"DELETE FROM `users` WHERE userId = ?";

	private static final String GET_ALL_QUERY =
			"SELECT * FROM `users`";

	@Override
	public void addUser(User user) throws DAOException {
		try (Connection con = DBconnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(ADD_QUERY)) {
			Timestamp now = new Timestamp(System.currentTimeMillis());
			ps.setString(1, user.getUsername());
			ps.setString(2, user.getPassword());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getAddress());
			ps.setString(5, user.getRole());
			ps.setTimestamp(6, now);
			ps.setTimestamp(7, now);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw DAOException.from("Could not add the user", e);
		}
	}

	@Override
	public User getUser(int userId) throws DAOException {
		try (Connection con = DBconnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(GET_QUERY)) {
			ps.setInt(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapUser(rs);
				}
			}
		} catch (SQLException e) {
			throw DAOException.from("Could not read the user", e);
		}
		return null;   // not found
	}

	@Override
	public boolean updateUser(User user) throws DAOException {
		try (Connection con = DBconnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(UPDATE_QUERY)) {
			ps.setString(1, user.getEmail());
			ps.setString(2, user.getAddress());
			ps.setString(3, user.getRole());
			ps.setInt(4, user.getUserId());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			throw DAOException.from("Could not update the user", e);
		}
	}

	@Override
	public boolean updatePassword(int userId, String hashedPassword) throws DAOException {
		try (Connection con = DBconnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(UPDATE_PASSWORD_QUERY)) {
			ps.setString(1, hashedPassword);
			ps.setInt(2, userId);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			throw DAOException.from("Could not change the password", e);
		}
	}

	@Override
	public boolean updateLastLogin(int userId) throws DAOException {
		try (Connection con = DBconnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(UPDATE_LAST_LOGIN_QUERY)) {
			ps.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
			ps.setInt(2, userId);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			throw DAOException.from("Could not save the login time", e);
		}
	}

	@Override
	public boolean deleteUser(int userId) throws DAOException {
		try (Connection con = DBconnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(DELETE_QUERY)) {
			ps.setInt(1, userId);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			throw DAOException.from("Could not delete the user", e);
		}
	}

	@Override
	public List<User> getAllUser() throws DAOException {
		List<User> users = new ArrayList<>();
		try (Connection con = DBconnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(GET_ALL_QUERY);
			 ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				users.add(mapUser(rs));
			}
		} catch (SQLException e) {
			throw DAOException.from("Could not read the users", e);
		}
		return users;   // empty list if nothing found, never null
	}

	// Converts the current row of the ResultSet into a User object
	private User mapUser(ResultSet rs) throws SQLException {
		User user = new User(
				rs.getString("username"),
				rs.getString("password"),
				rs.getString("email"),
				rs.getString("address"),
				rs.getString("role"));
		user.setUserId(rs.getInt("userId"));          // the old code forgot this line
		user.setCreatedDate(rs.getTimestamp("createdDate"));
		user.setLastLoginDate(rs.getTimestamp("lastLoginDate"));
		return user;
	}
}
