package com.irfan.operation;



import java.util.List;

import com.irfan.DAO.RestaurantDAO;
import com.irfan.exception.DAOException;
import com.irfan.model.Restaurant;
import com.irfan.utility.InputHelper;

public class RestaurantOperation {

	private final InputHelper in;
	private final RestaurantDAO restaurantDAO;

	public RestaurantOperation(InputHelper in, RestaurantDAO restaurantDAO) {
		this.in = in;
		this.restaurantDAO = restaurantDAO;
	}

	// Called from Lunch: shows the restaurant menu and performs one operation
	public void start() throws DAOException {
		System.out.println("\n--- RESTAURANT ---");
		System.out.println("1. Insert Restaurant\n"
				+ "2. Get Restaurant Details By Id\n"
				+ "3. Update Restaurant Rating\n"
				+ "4. Delete Restaurant\n"
				+ "5. Get All Restaurants");

		switch (in.readInt("Enter the Choice:")) {
		case 1: addRestaurant();          break;
		case 2: showRestaurant();         break;
		case 3: updateRestaurantRating(); break;
		case 4: deleteRestaurant();       break;
		case 5: showAllRestaurants();     break;
		default:
			System.out.println("Please Enter Right Choice");
		}
	}

	private void addRestaurant() throws DAOException {
		String name = in.readText("Enter the Restaurant Name:");
		String cuisineType = in.readText("Enter the Cuisine Type:");
		int deliveryTime = in.readInt("Enter the Delivery Time (minutes):");
		String address = in.readText("Enter the Address:");
		int adminUserId = in.readInt("Enter the Admin UserId:");
		double rating = in.readDouble("Enter the Rating:");
		boolean isActive = in.readBoolean("Is Active? (yes/no):");
		String imagePath = in.readText("Enter the Image Path:");

		restaurantDAO.addRestaurant(new Restaurant(name, cuisineType, deliveryTime,
				address, adminUserId, rating, isActive, imagePath));
		System.out.println("Inserted");
	}

	private void showRestaurant() throws DAOException {
		int restaurantId = in.readInt("Enter the RestaurantId:");
		Restaurant r = restaurantDAO.getRestaurant(restaurantId);

		if (r == null) {
			System.out.println("NO RESTAURANT FOUND BY THIS ID");
			return;
		}
		System.out.println("Name          : " + r.getName());
		System.out.println("Cuisine       : " + r.getCuisineType());
		System.out.println("Delivery Time : " + r.getDeliveryTime() + " min");
		System.out.println("Address       : " + r.getAddress());
		System.out.println("Admin UserId  : " + r.getAdminUserId());
		System.out.println("Rating        : " + r.getRating());
		System.out.println("Active        : " + r.isActive());
		System.out.println("Image Path    : " + r.getImagePath());
	}

	private void updateRestaurantRating() throws DAOException {
		int restaurantId = in.readInt("Enter the RestaurantId:");
		Restaurant r = restaurantDAO.getRestaurant(restaurantId);

		if (r == null) {
			System.out.println("NO RESTAURANT FOUND BY THIS ID");
			return;
		}
		r.setRating(in.readDouble("Enter the new Rating:"));
		restaurantDAO.updateRestaurant(r);
		System.out.println("Updated");
	}

	private void deleteRestaurant() throws DAOException {
		int restaurantId = in.readInt("Enter the RestaurantId:");

		if (restaurantDAO.deleteRestaurant(restaurantId)) {
			System.out.println("Restaurant Deleted");
		} else {
			System.out.println("Restaurant Id not Found");
		}
	}

	private void showAllRestaurants() throws DAOException {
		List<Restaurant> restaurants = restaurantDAO.getAllRestaurant();
		for (Restaurant r : restaurants) {
			System.out.printf("|%-2d |%-15s |%-10s |%-4d |%-15s |%-4.1f |%-5b%n",
					r.getRestaurantId(), r.getName(), r.getCuisineType(),
					r.getDeliveryTime(), r.getAddress(), r.getRating(), r.isActive());
		}
	}
}

