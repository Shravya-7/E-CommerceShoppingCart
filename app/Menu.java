package app;

public class Menu {

    public static void printMainMenu() {

        System.out.println();
        System.out.println("==== E-Commerce Cart System ====");
        System.out.println("1. View Cart");
        System.out.println("2. Checkout");
        System.out.println("3. Save Cart");
        System.out.println("4. Load Cart");
        System.out.println("0. Exit");
    }

    public static void printDiscountMenu() {

        System.out.println();
        System.out.println("Select Discount");
        System.out.println("1. 10% Discount");
        System.out.println("2. Flat Rs.200 Discount");
        System.out.println("3. Buy 2 Get 1");
        System.out.println("4. No Discount");
    }

    public static void printPaymentMenu() {

        System.out.println();
        System.out.println("Select Payment");
        System.out.println("1. Card");
        System.out.println("2. UPI");
        System.out.println("3. Cash On Delivery");
    }
}
