package com.irfan.main;

import java.sql.SQLException;
import java.util.Scanner;

import com.irfan.DAOimp.MenuDAOImp;
import com.irfan.DAOimp.OrderDAOImp;
import com.irfan.DAOimp.OrderItemDAOImp;
import com.irfan.DAOimp.RestaurantDAOImp;
import com.irfan.DAOimp.UserDAOImp1;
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

			MenuDAOImp menuDAO = new MenuDAOImp();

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
					case 1: userOperation.start();       break;
					case 2: restaurantOperation.start(); break;
					case 3: menuOperation.start();       break;
					case 4: orderOperation.start();      break;
					case 0: running = false;             break;
					default:
						System.out.println("Please Enter Right Choice");
					}
				} catch (SQLException e) {
					// a database error should not close the whole program
					e.printStackTrace();
				}
			}
			System.out.println("Bye!");
		}
	}
}
