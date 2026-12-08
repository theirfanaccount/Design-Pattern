package com.irfan.operation;


import java.sql.SQLException;
import java.util.List;

import com.irfan.DAOimp.UserDAOImp1;
import com.irfan.model.User;
import com.irfan.utility.InputHelper;

public class UserOperation {

	private final InputHelper in;
	private final UserDAOImp1 userDAO;

	public UserOperation(InputHelper in, UserDAOImp1 userDAO) {
		this.in = in;
		this.userDAO = userDAO;
	}

	// Called from Lunch: shows the user menu and performs one operation
	public void start() throws SQLException {
		System.out.println("\n--- USER ---");
		System.out.println("1. Insert User\n"
				+ "2. Get User Details By UserId\n"
				+ "3. Update User Email\n"
				+ "4. Delete User\n"
				+ "5. Get All User Details");

		switch (in.readInt("Enter the Choice:")) {
		case 1: addUser();         break;
		case 2: showUser();        break;
		case 3: updateUserEmail(); break;
		case 4: deleteUser();      break;
		case 5: showAllUsers();    break;
		default:
			System.out.println("Please Enter Right Choice");
		}
	}

	private void addUser() throws SQLException {
		String username = in.readText("Enter the Username:");
		String password = in.readText("Enter the Password:");
		String email = in.readText("Enter the User Email:");
		String address = in.readText("Enter the User Address:");
		String role = in.readText("Enter the Role:");

		userDAO.addUser(new User(username, password, email, address, role));
		System.out.println("Inserted");
	}

	private void showUser() throws SQLException {
		int userId = in.readInt("Enter the UserId:");
		User user = userDAO.getUser(userId);

		if (user == null) {
			System.out.println("NO USER FOUND BY THIS ID");
			return;
		}
		System.out.println("Username : " + user.getUsername());
		System.out.println("Email    : " + user.getEmail());
		System.out.println("Address  : " + user.getAddress());
		System.out.println("Role     : " + user.getRole());
	}

	private void updateUserEmail() throws SQLException {
		int userId = in.readInt("Enter the UserId:");
		User user = userDAO.getUser(userId);

		if (user == null) {
			System.out.println("NO USER FOUND BY THIS ID");
			return;
		}
		user.setEmail(in.readText("Enter the new Email:"));
		userDAO.updateUser(user);
		System.out.println("Updated");
	}

	private void deleteUser() throws SQLException {
		int userId = in.readInt("Enter the UserId:");

		if (userDAO.deleteUser(userId)) {
			System.out.println("User Deleted");
		} else {
			System.out.println("User Id not Found");
		}
	}

	private void showAllUsers() throws SQLException {
		List<User> users = userDAO.getAllUser();
		for (User u : users) {
			System.out.printf("|%-2d |%-10s |%-20s |%-10s |%-10s%n",
					u.getUserId(), u.getUsername(), u.getEmail(), u.getAddress(), u.getRole());
		}
	}
}