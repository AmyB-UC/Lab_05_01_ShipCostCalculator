import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // Declare variables for item price, shipping cost, and total price
        double itemPrice = 0;
        double shippingCost = 0;
        double totalPrice = 0;
        String trash = "";

        // Prompt the user to enter the price of an item
        System.out.print("Enter item price: $");

        // Check if the input is a valid double
        if (in.hasNextDouble())
        {
            // Read in the item price
            itemPrice = in.nextDouble();
            in.nextLine();

            // If item price is $100 or more, shipping is free
            if (itemPrice >= 100)
                shippingCost = 0;
                // Otherwise, shipping is 2% of the item price
            else
                shippingCost = itemPrice * 0.02;

            // Calculate total price
            totalPrice = itemPrice + shippingCost;

            // Output the results
            System.out.println("Shipping: $" + shippingCost);
            System.out.println("Total:    $" + totalPrice);
        }
        else
        {
            // Invalid input
            trash = in.nextLine();
            System.out.println("Invalid input. Please run again.");
        }
    }
}