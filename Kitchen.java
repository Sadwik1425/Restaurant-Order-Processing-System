public class Kitchen extends Thread{
    
    private Order order;
    private String workerName;


    Kitchen(Order order, String workerName) {
        this.order = order;
        this.workerName = workerName;
    }

    @Override
    public void run() {

        order.setStatus(OrderStatus.PREPARING);

     System.out.println(workerName + " started preparing order.");
    
        try {
            Thread.sleep(5000); 
        } catch (Exception e) {
            System.out.println("work Interrupted");
             Thread.currentThread().interrupt();
            return;
        }

          order.setStatus(OrderStatus.READY);

        System.out.println(workerName + " completed the order.");

        order.displayOrder();

        System.out.println("Total: " + order.calculateTotal());
       System.out.println("Status: " + order.getStatus());

    }
}
