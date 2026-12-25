# Product Management System

Assignment 1 — Classes and methods (Object-Oriented Programming).

## Structure

- `src/Product.java` — stores product data: private attributes (`id`, `name`, `category`, `price`),
  getters, setters for `name`/`category`/`price`, two constructors, automatic ID generation
  via a `private static int idGenerator`, and an overridden `toString()`.
- `src/Main.java` — creates an array of five products (using both constructors) and prints them with a `for` loop.

## Run

```bash
javac -d out src/*.java
java -cp out Main
```

## Expected output

```
===== PRODUCT MANAGEMENT SYSTEM =====

ID: 1, Name: Smartphone, Category: Electronics, Price: 320000.0
ID: 2, Name: Desk Lamp, Category: Home, Price: 12500.0
ID: 3, Name: Fountain Pen, Category: Stationery, Price: 4800.0
ID: 4, Name: Running Shoes, Category: Sports, Price: 42000.0
ID: 5, Name: Coffee Maker, Category: Appliances, Price: 67000.0
```
