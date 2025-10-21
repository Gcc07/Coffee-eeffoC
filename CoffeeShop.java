public class CoffeeShop {
    // TODO 1: Change the class name to CoffeeShop

    public static void main(String[] args) {
        // TODO 2: Create three CoffeeOrder objects
        // Use a different constructor each time

        CoffeeOrder coffee_1 = new CoffeeOrder();
        CoffeeOrder coffee_2 = new CoffeeOrder("Short");
        CoffeeOrder coffee_3 = new CoffeeOrder("Tall", "Iced Caramel Macchiato");
        
        // TODO 3: Call describeOrder() on each and print the result
        System.out.println(coffee_1.describeOrder());
        System.out.println(coffee_2.describeOrder());
        System.out.println(coffee_3.describeOrder());
        // TODO 4: Print the total number of orders using
        // CoffeeOrder.getTotalOrders()
        CoffeeOrder.getTotalOrders();
    }
}
