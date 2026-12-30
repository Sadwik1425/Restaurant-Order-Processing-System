import java.util.ArrayList;
public class Order {
    private ArrayList<OrderItem> OrderItems;
    private OrderStatus status = OrderStatus.PENDING;

    Order() {
        OrderItems = new ArrayList<>();
    }

    public void addItem(FoodItem food, int quantity) {
        OrderItem item = new OrderItem(food, quantity);
        OrderItems.add(item);
        System.out.println(food.getFoodName() + " added to order.");
    }

    public void displayOrder() {
        System.out.println("======= CUSTOMER ORDER =======");
         
        for(OrderItem item : OrderItems) {
            System.out.println(item.getFood().getFoodName() + " | Quantity: " + item.getQuantity() + " - Rs. " + item.getTotalPrice());
        }
    }

    public double calculateTotal() {
        
        double total = 0;

        for(OrderItem item : OrderItems) {
            total += item.getTotalPrice();
        }

        return total;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
