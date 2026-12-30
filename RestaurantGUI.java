import javax.swing.*;

public class RestaurantGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Restaurant Order System");

        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Create a customer order
Order[] currentOrder = {new Order()};
OrderManager orderManager = new OrderManager();

       // Create food objects using FoodItem class
FoodItem[] menuItems = {
    new FoodItem("Pizza", 250),
    new FoodItem("Burger", 120),
    new FoodItem("Dosa", 60)
};

      

        // Heading
        JLabel heading = new JLabel("Restaurant Food Menu");
        heading.setBounds(200, 30, 250, 30);
        frame.add(heading);

        // Food selection
        JLabel foodLabel = new JLabel("Select Food:");
        foodLabel.setBounds(50, 100, 100, 30);
        frame.add(foodLabel);

        String[] foods = {"Pizza", "Burger", "Dosa"};

        JComboBox<String> foodDropdown = new JComboBox<>(foods);
        foodDropdown.setBounds(160, 100, 150, 30);
        frame.add(foodDropdown);

        // Quantity selection
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(50, 160, 100, 30);
        frame.add(quantityLabel);

        JSpinner quantitySpinner = new JSpinner(
            new SpinnerNumberModel(1, 1, 100, 1)
        );

        quantitySpinner.setBounds(160, 160, 150, 30);
        frame.add(quantitySpinner);

        // Add button
        JButton addButton = new JButton("Add to Order");
        addButton.setBounds(160, 220, 150, 35);
        frame.add(addButton);

        // Order summary
         JTextArea orderArea = new JTextArea();
          orderArea.setBounds(50, 270, 450, 70);
          orderArea.setEditable(false);
          frame.add(orderArea);

         JLabel totalLabel = new JLabel("Total: Rs. 0.0");
          totalLabel.setBounds(50, 345, 250, 30);
          frame.add(totalLabel);

// Clear order button
JButton clearButton = new JButton("Clear Order");
clearButton.setBounds(350, 345, 130, 30);
frame.add(clearButton);
JButton placeOrderButton = new JButton("Place Order");
placeOrderButton.setBounds(350, 220, 130, 35);
frame.add(placeOrderButton);
JButton viewOrdersButton = new JButton("View All Orders");
viewOrdersButton.setBounds(50, 380, 150, 35);
frame.add(viewOrdersButton);

// Button action
addButton.addActionListener(e -> {

    int selectedIndex = foodDropdown.getSelectedIndex();

    // Get selected FoodItem
    FoodItem selectedItem = menuItems[selectedIndex];

    String selectedFood = selectedItem.getFoodName();

    int quantity = (int) quantitySpinner.getValue();

    // Add item to actual Order object
    currentOrder[0].addItem(selectedItem, quantity);

    // Calculate total using Order class
   OrderItem orderItem = new OrderItem(selectedItem, quantity);

double subtotal = orderItem.getTotalPrice();

    double total = currentOrder[0].calculateTotal();

    // Display order
    orderArea.append(
        selectedFood + " | Quantity: " + quantity
        + " | Subtotal: Rs. " + subtotal + "\n"
    );

    totalLabel.setText("Total: Rs. " + total);

});

// Clear button action
clearButton.addActionListener(e -> {

    // Create a fresh order
    currentOrder[0] = new Order();

    orderArea.setText("");

    totalLabel.setText("Total: Rs. 0.0");

});

placeOrderButton.addActionListener(e -> {

    // Save the current order inside OrderManager
    orderManager.addOrder(currentOrder[0]);

    // Show confirmation
    JOptionPane.showMessageDialog(frame, "Order placed successfully!");

    // Create a fresh order for the next customer
    currentOrder[0] = new Order();

    // Clear the previous order details
    orderArea.setText("");
    totalLabel.setText("Total: Rs. 0.0");

});

        frame.setVisible(true);
    }
}
