import java.util.ArrayList;
public class OrderManager {
    
    private ArrayList<Order> orders;

    OrderManager() {

        orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);
        System.out.println("Order added successfully");
    }

    public void displayAllOrders() {
        System.out.println("======= ALL RESTAURANT ORDERS =======");

        for(int i=0; i<orders.size(); i++) {

            System.out.println("\nOrder Number: " + (i+1));
            orders.get(i).displayOrder();
            System.out.println("Total: Rs. " + orders.get(i).calculateTotal());
        }
    }
}
