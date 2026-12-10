USE my_restaurant;

-- "order" is a reserved word in SQL, so the table is called orders
CREATE TABLE orders (
    orderId          INT AUTO_INCREMENT PRIMARY KEY,
    userId           INT           NOT NULL,
    restaurantId     INT           NOT NULL,
    orderStatus      VARCHAR(20)   NOT NULL DEFAULT 'PLACED',
    totalAmount      DECIMAL(10,2) NOT NULL,
    deliveryAddress  VARCHAR(255)  NOT NULL,
    orderDate        TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_orders_user
        FOREIGN KEY (userId) REFERENCES users(userId),
    CONSTRAINT fk_orders_restaurant
        FOREIGN KEY (restaurantId) REFERENCES restaurants(restaurantId)
);

CREATE TABLE order_items (
    orderItemId  INT AUTO_INCREMENT PRIMARY KEY,
    orderId      INT           NOT NULL,
    menuId       INT           NOT NULL,
    quantity     INT           NOT NULL CHECK (quantity > 0),
    price        DECIMAL(8,2)  NOT NULL,      -- price of ONE item when it was ordered
    CONSTRAINT fk_items_order
        FOREIGN KEY (orderId) REFERENCES orders(orderId) ON DELETE CASCADE,
    CONSTRAINT fk_items_menu
        FOREIGN KEY (menuId) REFERENCES menu(menuId)
);
