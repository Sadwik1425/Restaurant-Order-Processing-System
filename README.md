# Restaurant Order Processing System

## Project Overview

The Restaurant Order Processing System is a Java-based application designed to manage restaurant food orders. It allows customers to select food items, specify quantities, calculate bills, and place orders through a graphical user interface.

The project demonstrates core Java concepts, object-oriented programming, Java Collections, multithreading, and GUI development using Java Swing.

## Features

- **Food Selection:** Select food items such as Pizza, Burger, and Dosa.
- **Quantity Management:** Choose the required quantity of each food item.
- **Order Management:** Create and manage customer orders.
- **Automatic Bill Calculation:** Calculate the subtotal and total price automatically.
- **Multiple Orders:** Store and manage multiple customer orders using ArrayList.
- **Multithreading:** Simulate parallel kitchen order preparation using Java threads.
- **Order Status Tracking:** Track order status using Java enums.
- **Graphical User Interface:** Interact with the application through Java Swing.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework (ArrayList)
- Multithreading
- Java Swing
- Git and GitHub

## Project Structure

```text
Restaurant-Order-Processing-System/
│
├── FoodItem.java
├── Menu.java
├── OrderItem.java
├── Order.java
├── OrderManager.java
├── OrderStatus.java
├── Kitchen.java
├── Main.java
├── RestaurantGUI.java
│
├── .gitignore
└── README.md
```

## How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/Sadwik1425/Restaurant-Order-Processing-System.git
   ```

2. Open the project folder in VS Code.

3. Make sure Java JDK is installed.

4. Run `RestaurantGUI.java` to launch the graphical application.

5. Select a food item, choose its quantity, and click **Add to Order**.

6. Click **Place Order** to submit the order.

## Concepts Demonstrated

- Classes and Objects
- Encapsulation
- Constructors
- ArrayList
- Object Relationships
- Enums
- Inheritance
- Method Overriding
- Multithreading
- Event Handling using Java Swing

## Future Improvements

- Connect the GUI with the kitchen order preparation workflow.
- Add database integration to store customer orders.
- Add customer details and order history.
- Implement order cancellation and payment functionality.
- Improve the user interface and validation.

## Author

Developed as a Java learning project to practice object-oriented programming and application development.