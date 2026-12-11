package com.irfan.main;

import java.util.Scanner;

import com.irfan.DAO.MenuDAO;
import com.irfan.DAOimp.MenuDAOImp;
import com.irfan.DAOimp.OrderDAOImp;
import com.irfan.DAOimp.OrderItemDAOImp;
import com.irfan.DAOimp.RestaurantDAOImp;
import com.irfan.DAOimp.UserDAOImp1;
import com.irfan.exception.DAOException;
import com.irfan.operation.MenuOperation;
import com.irfan.operation.OrderOperation;
import com.irfan.operation.RestaurantOperation;
import com.irfan.operation.UserOperation;
import com.irfan.utility.InputHelper;

// Business Class
public class Lunch {

	public static void main(String[] args) {

		try (Scanner scan = new Scanner(System.in)) {
			InputHelper in = new InputHelper(scan);

			MenuDAO menuDAO = new MenuDAOImp();

			UserOperation userOperation = new UserOperation(in, new UserDAOImp1());
			RestaurantOperation restaurantOperation = new RestaurantOperation(in, new RestaurantDAOImp());
			MenuOperation menuOperation = new MenuOperation(in, menuDAO);
			OrderOperation orderOperation =
					new OrderOperation(in, new OrderDAOImp(), new OrderItemDAOImp(), menuDAO);

			boolean running = true;
			while (running) {
				System.out.println("\n===== SELECT TABLE =====");
				System.out.println("1. User\n2. Restaurant\n3. Menu\n4. Order\n0. Exit");

				try {
					switch (in.readInt("Enter the Choice:")) {
					case 1: userOperation.start();      
						break;
					case 2: try {
							restaurantOperation.start();
						} catch (Exception e) {
							
							e.printStackTrace();
						} 
						break;
					case 3: try {
							menuOperation.start();
						} catch (Exception e) {
							e.printStackTrace();
						}       
						break;
					case 4: try {
							orderOperation.start();
						} catch (Exception e) {
							e.printStackTrace();
						}      
						break;
					case 0: 
						running = false;             
						break;
					default:
						System.out.println("Please Enter Right Choice");
					}
				} catch (DAOException e) {
					// a database error should not close the whole program
					System.out.println("Error: " + e.getMessage());
					System.out.println("Details: " + e.getCause().getMessage());
				}
			}
			System.out.println("Bye!");
		}
	}
}
