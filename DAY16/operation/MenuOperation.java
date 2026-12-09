package com.irfan.operation;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import com.irfan.DAO.MenuDAO;
import com.irfan.model.Menu;
import com.irfan.utility.InputHelper;

public class MenuOperation {

	private final InputHelper in;
	private final MenuDAO menuDAO;

	public MenuOperation(InputHelper in, MenuDAO menuDAO) {
		this.in = in;
		this.menuDAO = menuDAO;
	}

	// Called from Lunch: shows the menu options and performs one operation
	public void start() throws SQLException {
		System.out.println("\n--- MENU ---");
		System.out.println("1. Insert Menu Item\n"
				+ "2. Get Menu Item By Id\n"
				+ "3. Update Item Price\n"
				+ "4. Change Item Availability\n"
				+ "5. Delete Menu Item\n"
				+ "6. Get All Menu Items\n"
				+ "7. Get Menu Of One Restaurant");

		switch (in.readInt("Enter the Choice:")) {
		case 1: addMenu();                 break;
		case 2: showMenu();                break;
		case 3: updateMenuPrice();         break;
		case 4: updateMenuAvailability();  break;
		case 5: deleteMenu();              break;
		case 6: showAllMenu();             break;
		case 7: showMenuByRestaurant();    break;
		default:
			System.out.println("Please Enter Right Choice");
		}
	}

	private void addMenu() throws SQLException {
		int restaurantId = in.readInt("Enter the RestaurantId:");
		String itemName = in.readText("Enter the Item Name:");
		String description = in.readText("Enter the Description:");
		double price = readPrice("Enter the Price:");
		boolean isAvailable = in.readBoolean("Is Available? (yes/no):");
		String imagePath = in.readText("Enter the Image Path:");

		try {
			menuDAO.addMenu(new Menu(restaurantId, itemName, description, price, isAvailable, imagePath));
			System.out.println("Inserted");
		} catch (SQLIntegrityConstraintViolationException e) {
			// the foreign key on restaurantId rejected the row
			System.out.println("No restaurant found with id " + restaurantId + ". Add the restaurant first.");
		}
	}

	private void showMenu() throws SQLException {
		int menuId = in.readInt("Enter the MenuId:");
		Menu m = menuDAO.getMenu(menuId);

		if (m == null) {
			System.out.println("NO MENU ITEM FOUND BY THIS ID");
			return;
		}
		System.out.println("Restaurant Id : " + m.getRestaurantId());
		System.out.println("Item Name     : " + m.getItemName());
		System.out.println("Description   : " + m.getDescription());
		System.out.println("Price         : " + m.getPrice());
		System.out.println("Available     : " + m.isAvailable());
		System.out.println("Image Path    : " + m.getImagePath());
	}

	private void updateMenuPrice() throws SQLException {
		int menuId = in.readInt("Enter the MenuId:");
		Menu m = menuDAO.getMenu(menuId);

		if (m == null) {
			System.out.println("NO MENU ITEM FOUND BY THIS ID");
			return;
		}
		m.setPrice(readPrice("Enter the new Price:"));
		if (menuDAO.updateMenu(m)) {
			System.out.println("Updated");
		} else {
			System.out.println("Update failed");
		}
	}

	private void updateMenuAvailability() throws SQLException {
		int menuId = in.readInt("Enter the MenuId:");
		Menu m = menuDAO.getMenu(menuId);

		if (m == null) {
			System.out.println("NO MENU ITEM FOUND BY THIS ID");
			return;
		}
		m.setAvailable(in.readBoolean("Is Available? (yes/no):"));
		if (menuDAO.updateMenu(m)) {
			System.out.println("Updated");
		} else {
			System.out.println("Update failed");
		}
	}

	private void deleteMenu() throws SQLException {
		int menuId = in.readInt("Enter the MenuId:");

		if (menuDAO.deleteMenu(menuId)) {
			System.out.println("Menu Item Deleted");
		} else {
			System.out.println("Menu Id not Found");
		}
	}

	private void showAllMenu() throws SQLException {
		printMenuList(menuDAO.getAllMenu());
	}

	private void showMenuByRestaurant() throws SQLException {
		int restaurantId = in.readInt("Enter the RestaurantId:");
		List<Menu> items = menuDAO.getMenuByRestaurant(restaurantId);

		if (items.isEmpty()) {
			System.out.println("NO MENU ITEMS FOUND FOR THIS RESTAURANT");
			return;
		}
		printMenuList(items);
	}

	// ---------- helpers ----------

	// Keeps asking until the price is not negative
	private double readPrice(String prompt) {
		while (true) {
			double price = in.readDouble(prompt);
			if (price >= 0) {
				return price;
			}
			System.out.println("Price cannot be negative.");
		}
	}

	private void printMenuList(List<Menu> items) {
		for (Menu m : items) {
			System.out.printf("|%-3d |%-3d |%-20s |%-8.2f |%-5b%n",
					m.getMenuId(), m.getRestaurantId(), m.getItemName(), m.getPrice(), m.isAvailable());
		}
	}
}