package com.irfan.DAO;
import java.sql.SQLException;
import java.util.List;

import com.irfan.model.User;
public interface UserDAO {
	void addUser(User user);
	User getUser(int userId) throws SQLException;
	boolean updateUser(User user);
	boolean deleteUser(int userId);
	List<User> getAllUser();
	
}
