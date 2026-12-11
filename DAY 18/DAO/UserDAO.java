package com.irfan.DAO;

import java.util.List;

import com.irfan.exception.DAOException;
import com.irfan.model.User;

public interface UserDAO {

	void addUser(User user) throws DAOException;

	User getUser(int userId) throws DAOException;

	// Updates email, address and role. The password is changed only by updatePassword.
	boolean updateUser(User user) throws DAOException;

	// Receives the ALREADY HASHED password
	boolean updatePassword(int userId, String hashedPassword) throws DAOException;

	boolean updateLastLogin(int userId) throws DAOException;

	boolean deleteUser(int userId) throws DAOException;

	List<User> getAllUser() throws DAOException;
}
