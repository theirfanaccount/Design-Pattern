package com.irfan.main;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.irfan.DAOimp.UserDAOImp1;
import com.irfan.model.User;

//Business Class
public class Lunch {
	public static void main(String[] args) {
		UserDAOImp1 UDAO1 = new UserDAOImp1();
		int userId = 0;
		try(Scanner scan = new Scanner(System.in)) {
			switch(operationChoice(scan)) {
			case 1:
				User u1 = insertUser(scan);
				UDAO1.addUser(u1);
				System.out.println("Inserted");
				break;
			case 2:
				userId = readInt(scan, "Enter UserId");
				User userDetails = UDAO1.getUser(userId);
				getUser(userDetails);
				break;
			case 3:
				userId = readInt(scan, "Enter the userID");
				String newEmail = readText(scan,"Enter the new Email:");
				User gotUser = UDAO1.getUser(userId);
				gotUser.setUserId(userId);
				gotUser.setEmail(newEmail);
				UDAO1.updateUser(gotUser);
				System.out.println("Updated");
				break;
			case 4:
				userId = readInt(scan, "Enter the UserId:");
				if(UDAO1.deleteUser(userId)) {
					System.out.println("User Deleted");
				}
				else {
					System.out.println("User Id not Found");
				}
				
				break;
			case 5:
				List<User> users = UDAO1.getAllUser();    
				printAllUser(users);
				break;
			default :
				System.out.println("Please Enter Right Choice");
			}
			
		}
		catch (InputMismatchException e) {
			System.out.println(e.getMessage());
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private static String readText(Scanner scan,String prompt) {
			System.out.println(prompt);
			return scan.nextLine().trim();
		
	}
	private static int readInt(Scanner scan, String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(scan, prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
	}
	private static User insertUser(Scanner scan) {
		String  username = readText(scan, "Enter the Username: ");
		String password = readText(scan, "Enter the Password");
		String email = readText(scan, "Enter the User Email:");
		String address = readText(scan, "Enter the User Address");
		String role = readText(scan, "Enter the Role");
		
		return new User(username,password,email,address,role);
		
	}
	private static void getUser(User userDetails) {
		if(userDetails!=null) {
			System.out.println("Username : "+userDetails.getUsername());
			System.out.println("Passsword : "+userDetails.getPassword());
			System.out.println("Email : "+userDetails.getEmail());
			System.out.println("Address : "+userDetails.getAddress());
			System.out.println("Role : "+userDetails.getRole());
		}
		else {
			System.out.println("NO USER FOUND BY THIS ID");
		}
	}
	private static int operationChoice(Scanner scan) {
		System.out.println("1. Insert User\n"
				+ "2. Get User Details By UserId\n"
				+ "3. Update User Details\n"
				+ "4. Delete User\n"
				+ "5. Get All User Details");
		return readInt(scan, "Enter the Choice:")	;
	}
	private static void  printAllUser(List<User> users) {
		for (User u : users) {
		    System.out.printf("|%-2d |%-10s |%-20s |%-10s |%-10s\n",u.getUserId(),u.getUsername(),u.getEmail(),u.getAddress(),u.getRole());
		}
	}
}

