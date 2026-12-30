public class Main {
    public static void main(String[] args) throws InterruptedException {
        

          FoodItem pizza = new FoodItem("Pizza", 250);
        FoodItem burger = new FoodItem("Burger", 120);
        FoodItem dosa = new FoodItem("Dosa", 60); 
         

        Order order1 = new Order();
        order1.addItem(pizza, 2);
        Order order2 = new Order();
        order2.addItem(burger, 3);
        Order order3 = new Order();
        order3.addItem(dosa, 1);

        OrderManager manager = new OrderManager();

        manager.addOrder(order1);
        manager.addOrder(order2);
        manager.addOrder(order3);

       Kitchen worker1 = new Kitchen(order1, "Worker 1");
        Kitchen worker2 = new Kitchen(order2, "Worker 2");
        Kitchen worker3 = new Kitchen(order3, "Worker 3");

        worker1.start();
        worker2.start();
        worker3.start();       

        worker1.join();
        worker2.join();
        worker3.join(); 
        System.out.println("All Orders completed!");
    }
}
