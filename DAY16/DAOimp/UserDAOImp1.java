package com.irfan.DAOimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.irfan.DAO.UserDAO;
import com.irfan.model.User;
import com.irfan.utility.DBconnection;

public class UserDAOImp1 implements UserDAO {
//	------------Add User--------------
	@Override
	public void addUser(User user) {
		//Insert Query
		 String add_user = "INSERT INTO `users` (`username`, `password`, `email`, `address`, `role`, "
		        + "`createdDate`, `lastLoginDate`) "
		        + "VALUES (?, ?, ?, ?, ?, ?, ?)";
		
		try(Connection connection = DBconnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(add_user)){
			preparedStatement.setString(1, user.getUsername());
			preparedStatement.setString(2,user.getPassword());
			preparedStatement.setString(3,user.getEmail());
			preparedStatement.setString(4,user.getAddress());
			preparedStatement.setString(5,user.getRole());
			preparedStatement.setTimestamp(6,new Timestamp(System.currentTimeMillis()));
			preparedStatement.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
			
			preparedStatement.executeUpdate();			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
//	----------Get User----------
	@Override
	public User getUser(int userId) throws SQLException {
		//Get_User Query
		 String get_user = "SELECT * FROM `users` WHERE `userid` = ?";
	    try (Connection connection = DBconnection.getConnection();
	         PreparedStatement preparedStatement = connection.prepareStatement(get_user)) {

	        preparedStatement.setInt(1, userId);                 // set the ? first

	        try (ResultSet result = preparedStatement.executeQuery()) {
	            if (result.next()) {                             // move to the first row
	                return map(result);                          // read it while still open
	            }
	        }
	    }
	    return null;                                             // no user with this id
	}
//	---------------Update User-----------------
	@Override
	public boolean updateUser(User user) {
		// Update Query
		 String update_user = "UPDATE `users` SET `password` = ?, `email` = ?,`address` = ?, `role` = ? "
				+ "WHERE `userId` = ?";
		 try(Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(update_user)){
			 	preparedStatement.setString(1,user.getPassword());
			 	preparedStatement.setString(2,user.getEmail());
				preparedStatement.setString(3,user.getAddress());
				preparedStatement.setString(4,user.getRole());
				preparedStatement.setInt(5, user.getUserId());
				
				return preparedStatement.executeUpdate() > 0;
			 
		 } catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
//	-------------Delete User-------------
	@Override
	public boolean deleteUser(int userId) {
		// Delete Query
		String Delete_Query = "DELETE FROM `users` WHERE `userId` = ?";
		try(Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Delete_Query)){
				preparedStatement.setInt(1, userId);
				return preparedStatement.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
// ------------Get All User--------------
	@Override
	public List<User> getAllUser() {
		//Get All User Query
	    String sql = "SELECT * FROM `users`";
	    List<User> users = new ArrayList<>();

	    try (Connection connection = DBconnection.getConnection();
	         PreparedStatement preparedStatement = connection.prepareStatement(sql);
	         ResultSet result = preparedStatement.executeQuery()) {

	        while (result.next()) {
	            User u = new User();
	            u.setUserId(result.getInt("userId"));
	            u.setUsername(result.getString("username"));
	            u.setEmail(result.getString("email"));
	            u.setAddress(result.getString("address"));
	            u.setRole(result.getString("role"));
	            users.add(u);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return users;   // empty list if nothing found, never null
	}
	public static User map(ResultSet result) throws SQLException {
		return new User(result.getString("username"),
				result.getString("password"),result.getString("email"),result.getString("address"),result.getString("role"));
	}
	
}
