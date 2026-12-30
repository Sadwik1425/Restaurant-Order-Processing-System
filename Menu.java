import java.util.ArrayList;

public class Menu {
    private ArrayList<FoodItem> foodItems;

    Menu() {
        foodItems = new ArrayList<>();
        foodItems.add(new FoodItem("Pizza", 250));
        foodItems.add(new FoodItem("Burger", 120));
        foodItems.add(new FoodItem("Biryani", 180));
        foodItems.add(new FoodItem("Dosa", 60));
        foodItems.add(new FoodItem("Ice Cream", 80));

    }
    
    public void displayMenu() {
        System.out.println("======= RESTAURANT MENU =======");

         
        for(int i=0; i<foodItems.size(); i++) {
            FoodItem food =  foodItems.get(i);

            System.out.println((i+1) + ". " +  food.getFoodName() + " - Rs. " + food.getPrice());
        }
    }
}
