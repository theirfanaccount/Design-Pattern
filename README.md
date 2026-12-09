# Food Delivery Web App (Java · JDBC · MySQL)

A console-based food delivery backend, built step by step as part of my **#LearningInPublic** backend journey. It uses the **DAO (Data Access Object) pattern**, so all SQL lives in one layer and the rest of the program never touches JDBC.

> The latest version is in the [`DAY16`](./DAY16) folder. Each `DAYxx` folder is a snapshot of the project on that day.

## Features

| Table | What you can do |
|---|---|
| **User** | Insert, get by id, update email, delete, list all |
| **Restaurant** | Insert, get by id, update, delete, list all |
| **Menu** | Insert, get by id, update price, change availability, delete, list all, list the menu of one restaurant |

- Menu items are linked to restaurants with a **foreign key** (`restaurantId`). Adding an item for a restaurant that doesn't exist shows a clear message.
- Deleting a restaurant also deletes its menu items (`ON DELETE CASCADE`).
- Input is validated: numbers and yes/no answers are asked again until valid, and prices cannot be negative.
- A database error doesn't close the program; you return to the main menu.

## Project structure

```
DAY16/
├── model/       Plain classes (User, Restaurant, Menu): one object = one table row
├── DAO/         Interfaces: which operations exist
├── DAOimp/      JDBC implementations: how each operation runs
├── operation/   Console menus for each table
├── utility/     DBconnection (connections), InputHelper (safe input)
└── main/        Lunch.java: the program entry point
```

How a request travels:

```
Lunch → XxxOperation → XxxDAO (interface) → XxxDAOImp (JDBC) → MySQL
```

## Requirements

- Java 17 or newer
- MySQL 8
- MySQL Connector/J (`mysql-connector-j`) added to the project's classpath

## Setup

**1. Create the database and tables**

```sql
CREATE DATABASE my_restaurant;
USE my_restaurant;

CREATE TABLE users (
    userId         INT AUTO_INCREMENT PRIMARY KEY,
    username       VARCHAR(100) NOT NULL,
    password       VARCHAR(255) NOT NULL,
    email          VARCHAR(150) NOT NULL,
    address        VARCHAR(255),
    role           VARCHAR(50)  NOT NULL,
    createdDate    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    lastLoginDate  TIMESTAMP NULL
);

CREATE TABLE restaurants (
    restaurantId  INT AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    cuisineType   VARCHAR(100),
    deliveryTime  INT,                 -- minutes
    address       VARCHAR(255),
    adminUserId   INT,                 -- userId of the admin who manages it
    rating        DOUBLE DEFAULT 0,
    isActive      BOOLEAN NOT NULL DEFAULT TRUE,
    imagePath     VARCHAR(255)
);

CREATE TABLE menu (
    menuId        INT AUTO_INCREMENT PRIMARY KEY,
    restaurantId  INT           NOT NULL,
    itemName      VARCHAR(100)  NOT NULL,
    description   VARCHAR(255),
    price         DECIMAL(8,2)  NOT NULL,
    isAvailable   BOOLEAN       NOT NULL DEFAULT TRUE,
    imagePath     VARCHAR(255),
    CONSTRAINT fk_menu_restaurant
        FOREIGN KEY (restaurantId) REFERENCES restaurants(restaurantId)
        ON DELETE CASCADE
);
```

**2. Set your database password**

The password is read from an environment variable, so it is never stored in the code.

```bash
# macOS / Linux
export DB_PASSWORD="your_mysql_password"

# Windows (PowerShell)
$env:DB_PASSWORD="your_mysql_password"
```

In Eclipse: *Run → Run Configurations → Environment → New* → name `DB_PASSWORD`.

The URL and username (`localhost:3306/my_restaurant`, `root`) are in `DAY16/utility/DBconnection.java`. Change them if yours differ.

**3. Run**

Run `DAY16/main/Lunch.java`. You will see:

```
===== SELECT TABLE =====
1. User
2. Restaurant
3. Menu
0. Exit
```

## Roadmap

- [x] User DAO
- [x] Restaurant DAO
- [x] Menu DAO
- [ ] Order and OrderItem DAOs
- [ ] Clean up UserDAO (consistent error handling)
- [ ] Custom exception so JDBC details don't leak out of the DAO
- [ ] Password hashing (no plain-text passwords)
- [ ] `BigDecimal` for prices
- [ ] Move to Spring Boot

## Other folders

- `DAY14`: first User DAO
- `DAY15`: Restaurant DAO added, `operation` package introduced
- `ShapeFactory`, `Day12.java`: earlier design-pattern practice

## Follow the journey

I post a short update on LinkedIn for each day: [add your LinkedIn profile link here].
