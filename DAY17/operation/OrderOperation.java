package com.irfan.operation;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.irfan.DAO.MenuDAO;
import com.irfan.DAO.OrderDAO;
import com.irfan.DAO.OrderItemDAO;
import com.irfan.model.Menu;
import com.irfan.model.Order;
import com.irfan.model.OrderItem;
import com.irfan.utility.InputHelper;

public class OrderOperation {

	private static final List<String> STATUSES =
			Arrays.asList("PLACED", "PREPARING", "OUT_FOR_DELIVERY", "DELIVERED", "CANCELLED");

	private final InputHelper in;
	private final OrderDAO orderDAO;
	private final OrderItemDAO orderItemDAO;
	private final MenuDAO menuDAO;       // used to check items and read their prices

	public OrderOperation(InputHelper in, OrderDAO orderDAO, OrderItemDAO orderItemDAO, MenuDAO menuDAO) {
		this.in = in;
		this.orderDAO = orderDAO;
		this.orderItemDAO = orderItemDAO;
		this.menuDAO = menuDAO;
	}

	// Called from Lunch: shows the order options and performs one operation
	public void start() throws SQLException {
		System.out.println("\n--- ORDER ---");
		System.out.println("1. Place Order\n"
				+ "2. Get Order Details By OrderId\n"
				+ "3. Update Order Status\n"
				+ "4. Cancel Order\n"
				+ "5. Delete Order\n"
				+ "6. Get All Orders\n"
				+ "7. Get Orders Of One User");

		switch (in.readInt("Enter the Choice:")) {
		case 1: placeOrder();         break;
		case 2: showOrder();          break;
		case 3: updateStatus();       break;
		case 4: cancelOrder();        break;
		case 5: deleteOrder();        break;
		case 6: showAllOrders();      break;
		case 7: showOrdersByUser();   break;
		default:
			System.out.println("Please Enter Right Choice");
		}
	}

	private void placeOrder() throws SQLException {
		int userId = in.readInt("Enter the UserId:");
		int restaurantId = in.readInt("Enter the RestaurantId:");
		String address = in.readText("Enter the Delivery Address:");

		List<OrderItem> items = new ArrayList<>();
		double total = 0;

		// keep adding items until the user types 0
		while (true) {
			int menuId = in.readInt("Enter the MenuId to add (0 to finish):");
			if (menuId == 0) {
				break;
			}
			Menu m = menuDAO.getMenu(menuId);
			if (m == null) {
				System.out.println("NO MENU ITEM FOUND BY THIS ID");
				continue;
			}
			if (m.getRestaurantId() != restaurantId) {
				System.out.println("This item belongs to another restaurant.");
				continue;
			}
			if (!m.isAvailable()) {
				System.out.println(m.getItemName() + " is not available right now.");
				continue;
			}
			int quantity = readQuantity();
			items.add(new OrderItem(menuId, quantity, m.getPrice()));   // price is saved with the item
			total += m.getPrice() * quantity;
			System.out.println("Added " + quantity + " x " + m.getItemName());
		}

		if (items.isEmpty()) {
			System.out.println("No items added. Order not placed.");
			return;
		}

		total = Math.round(total * 100) / 100.0;
		try {
			int orderId = orderDAO.placeOrder(new Order(userId, restaurantId, address, total), items);
			System.out.println("Order placed. OrderId: " + orderId + "  Total: " + total);
		} catch (SQLIntegrityConstraintViolationException e) {
			// the foreign key on userId or restaurantId rejected the row
			System.out.println("User or restaurant not found. Check the UserId and RestaurantId.");
		}
	}

	private void showOrder() throws SQLException {
		int orderId = in.readInt("Enter the OrderId:");
		Order o = orderDAO.getOrder(orderId);
		if (o == null) {
			System.out.println("NO ORDER FOUND BY THIS ID");
			return;
		}
		System.out.println("User Id       : " + o.getUserId());
		System.out.println("Restaurant Id : " + o.getRestaurantId());
		System.out.println("Status        : " + o.getOrderStatus());
		System.out.println("Address       : " + o.getDeliveryAddress());
		System.out.println("Order Date    : " + o.getOrderDate());
		System.out.println("Items:");
		for (OrderItem item : orderItemDAO.getItemsByOrder(orderId)) {
			Menu m = menuDAO.getMenu(item.getMenuId());
			String name = (m == null) ? "(item removed)" : m.getItemName();
			System.out.printf("  %-20s x%-3d @ %-8.2f = %.2f%n",
					name, item.getQuantity(), item.getPrice(), item.getQuantity() * item.getPrice());
		}
		System.out.println("Total         : " + o.getTotalAmount());
	}

	private void updateStatus() throws SQLException {
		int orderId = in.readInt("Enter the OrderId:");
		if (orderDAO.getOrder(orderId) == null) {
			System.out.println("NO ORDER FOUND BY THIS ID");
			return;
		}
		System.out.println("Statuses: " + STATUSES);
		String status = in.readText("Enter the new Status:").toUpperCase();
		if (!STATUSES.contains(status)) {
			System.out.println("Not a valid status.");
			return;
		}
		if (orderDAO.updateOrderStatus(orderId, status)) {
			System.out.println("Updated");
		} else {
			System.out.println("Update failed");
		}
	}

	// A customer can cancel only while the order is still PLACED
	private void cancelOrder() throws SQLException {
		int orderId = in.readInt("Enter the OrderId:");
		Order o = orderDAO.getOrder(orderId);
		if (o == null) {
			System.out.println("NO ORDER FOUND BY THIS ID");
			return;
		}
		if (!o.getOrderStatus().equals("PLACED")) {
			System.out.println("Order is already " + o.getOrderStatus() + ". It can't be cancelled now.");
			return;
		}
		if (orderDAO.updateOrderStatus(orderId, "CANCELLED")) {
			System.out.println("Order Cancelled");
		} else {
			System.out.println("Cancel failed");
		}
	}

	private void deleteOrder() throws SQLException {
		int orderId = in.readInt("Enter the OrderId:");
		if (orderDAO.deleteOrder(orderId)) {
			System.out.println("Order Deleted");
		} else {
			System.out.println("Order Id not Found");
		}
	}

	private void showAllOrders() throws SQLException {
		printOrderList(orderDAO.getAllOrders());
	}

	private void showOrdersByUser() throws SQLException {
		int userId = in.readInt("Enter the UserId:");
		List<Order> orders = orderDAO.getOrdersByUser(userId);
		if (orders.isEmpty()) {
			System.out.println("NO ORDERS FOUND FOR THIS USER");
			return;
		}
		printOrderList(orders);
	}

	// ---------- helpers ----------

	// Keeps asking until the quantity is at least 1
	private int readQuantity() {
		while (true) {
			int quantity = in.readInt("Enter the Quantity:");
			if (quantity >= 1) {
				return quantity;
			}
			System.out.println("Quantity must be at least 1.");
		}
	}

	private void printOrderList(List<Order> orders) {
		for (Order o : orders) {
			System.out.printf("|%-3d |user %-3d |rest %-3d |%-16s |%-9.2f |%s%n",
					o.getOrderId(), o.getUserId(), o.getRestaurantId(),
					o.getOrderStatus(), o.getTotalAmount(), o.getOrderDate());
		}
	}
}
