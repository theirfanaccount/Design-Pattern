package com.irfan.operation;

import java.util.List;

import com.irfan.DAO.UserDAO;
import com.irfan.exception.DAOException;
import com.irfan.model.User;
import com.irfan.utility.InputHelper;
import com.irfan.utility.PasswordHasher;

public class UserOperation {

	private static final int MIN_PASSWORD_LENGTH = 6;

	private final InputHelper in;
	private final UserDAO userDAO;     // the interface, not UserDAOImp1

	public UserOperation(InputHelper in, UserDAO userDAO) {
		this.in = in;
		this.userDAO = userDAO;
	}

	// Called from Lunch: shows the user menu and performs one operation
	public void start() throws DAOException {
		System.out.println("\n--- USER ---");
		System.out.println("1. Insert User\n"
				+ "2. Get User Details By UserId\n"
				+ "3. Update User Email\n"
				+ "4. Delete User\n"
				+ "5. Get All User Details\n"
				+ "6. Login\n"
				+ "7. Change Password");

		switch (in.readInt("Enter the Choice:")) {
		case 1: addUser();         break;
		case 2: showUser();        break;
		case 3: updateUserEmail(); break;
		case 4: deleteUser();      break;
		case 5: showAllUsers();    break;
		case 6: login();           break;
		case 7: changePassword();  break;
		default:
			System.out.println("Please Enter Right Choice");
		}
	}

	private void addUser() throws DAOException {
		String username = in.readText("Enter the Username:");
		String password = readNewPassword("Enter the Password:");
		String email = in.readText("Enter the User Email:");
		String address = in.readText("Enter the User Address:");
		String role = in.readText("Enter the Role:");

		// the plain password is hashed here and never reaches the database
		userDAO.addUser(new User(username, PasswordHasher.hash(password), email, address, role));
		System.out.println("Inserted");
	}

	private void showUser() throws DAOException {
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

	private void updateUserEmail() throws DAOException {
		int userId = in.readInt("Enter the UserId:");
		User user = userDAO.getUser(userId);
		if (user == null) {
			System.out.println("NO USER FOUND BY THIS ID");
			return;
		}
		user.setEmail(in.readText("Enter the new Email:"));
		if (userDAO.updateUser(user)) {
			System.out.println("Updated");
		} else {
			System.out.println("Update failed");
		}
	}

	private void deleteUser() throws DAOException {
		int userId = in.readInt("Enter the UserId:");
		if (userDAO.deleteUser(userId)) {
			System.out.println("User Deleted");
		} else {
			System.out.println("User Id not Found");
		}
	}

	private void showAllUsers() throws DAOException {
		List<User> users = userDAO.getAllUser();
		for (User u : users) {
			System.out.printf("|%-2d |%-10s |%-20s |%-10s |%-10s%n",
					u.getUserId(), u.getUsername(), u.getEmail(), u.getAddress(), u.getRole());
		}
	}

	private void login() throws DAOException {
		int userId = in.readInt("Enter the UserId:");
		String password = in.readText("Enter the Password:");
		User user = userDAO.getUser(userId);

		// same message for "no such user" and "wrong password", so it doesn't reveal which one failed
		if (user == null || !PasswordHasher.verify(password, user.getPassword())) {
			System.out.println("Wrong UserId or Password");
			return;
		}
		userDAO.updateLastLogin(userId);
		System.out.println("Login successful. Welcome " + user.getUsername() + " (" + user.getRole() + ")");
	}

	private void changePassword() throws DAOException {
		int userId = in.readInt("Enter the UserId:");
		User user = userDAO.getUser(userId);
		if (user == null) {
			System.out.println("NO USER FOUND BY THIS ID");
			return;
		}
		String oldPassword = in.readText("Enter the Old Password:");
		if (!PasswordHasher.verify(oldPassword, user.getPassword())) {
			System.out.println("Old password is wrong");
			return;
		}
		String newPassword = readNewPassword("Enter the New Password:");
		if (userDAO.updatePassword(userId, PasswordHasher.hash(newPassword))) {
			System.out.println("Password Changed");
		} else {
			System.out.println("Password change failed");
		}
	}

	// ---------- helpers ----------

	// Keeps asking until the password is long enough
	private String readNewPassword(String prompt) {
		while (true) {
			String password = in.readText(prompt);
			if (password.length() >= MIN_PASSWORD_LENGTH) {
				return password;
			}
			System.out.println("Password must be at least " + MIN_PASSWORD_LENGTH + " characters.");
		}
	}
}
