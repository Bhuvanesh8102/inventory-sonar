
public class InventoryApp {

    public static void main(String[] args) {

        int quantity = 10;
        int price = 50;

        int total = quantity * price;

        System.out.println("Total: " + total);

        // Unused variable
        int discount = 5;

        // Duplicate condition
        if (quantity > 0) {
            System.out.println("Stock available");
        }

        if (quantity > 0) {
            System.out.println("Product available");
        }
    }
}
