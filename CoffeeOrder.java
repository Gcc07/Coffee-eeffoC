public class CoffeeOrder {
    // TODO 1: Change the class name to CoffeeOrder

    // TODO 2: Create instance variables:
    // - size (String)
    String size;
    // - type (String)
    String type;
    // - orderID (String, make this one private)
    private String orderID;
    // TODO 3: Add a static int variable called totalOrders
    static int totalOrders;

    // TODO 4: Create a no-arg constructor
    public CoffeeOrder() {
    // Set size to "medium" and type to "black"
        this.size = "medium";
        this.type = "black";
    // Increment totalOrders
        totalOrders += 1; // This made me actually understand why static is 
    }
    // TODO 5: Create a constructor that takes a size only
    public CoffeeOrder(String size) {
        this.size = size;
    // Set type to "black" by default
        this.type = "black";
    // Increment totalOrders
        totalOrders += 1;
    }
    public CoffeeOrder(String size, String type) {
    // TODO 6: Create a constructor that takes size and type
        this.size = size;
        this.type = type;
    // Increment totalOrders
        totalOrders += 1;
    }
    
    // TODO 7: Create a method describeOrder() that returns something like "Order: medium black"
    public String describeOrder() {
        String order_description = "Order: " + this.size + " " + this.type;
        return order_description;
    }

    // TODO 8: Add a static method getTotalOrders() to return totalOrdersCo
    public static int getTotalOrders() {
        return totalOrders;
    }
}
