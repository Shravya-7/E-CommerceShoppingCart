package app;

import cart.Cart;
import cart.CartItem;

import order.Order;
import order.Invoice;

import payment.*;
import pricing.*;

import persistence.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner =
            new Scanner(System.in);

    public static void main(String[] args) {

        Cart cart = new Cart();

        boolean running = true;

        while (running) {

            Menu.printMainMenu();

            int choice =
                    InputHelper.readInt(
                            scanner,
                            "Choice: ",
                            0,
                            4
                    );

            switch (choice) {

                case 1:
                    viewCart(cart);
                    break;

                case 2:
                    checkout(cart);
                    break;

                case 3:
                    saveCart(cart);
                    break;

                case 4:
                    cart = loadCart();
                    break;

                case 0:
                    running = false;
                    break;
            }
        }

        System.out.println("Thank you.");
    }

    private static void viewCart(Cart cart) {

        List<CartItem> items =
                cart.getItems();

        if (items.isEmpty()) {

            System.out.println(
                    "Cart is empty.");

            return;
        }

        for (CartItem item : items) {

            System.out.println(
                    item.getProduct().getName()
                    + " x "
                    + item.getQuantity()
                    + " = "
                    + item.getLineTotal()
            );
        }

        System.out.println(
                "Subtotal: "
                        + cart.getSubtotal());
    }

    private static void checkout(
            Cart cart) {

        if (cart.getItems().isEmpty()) {

            System.out.println(
                    "Cannot checkout an empty cart.");
            return;
        }

        Discount discount =
                chooseDiscount();

        Order order =
                new Order(
                        cart.getItems(),
                        discount
                );

        PaymentMethod paymentMethod =
                choosePaymentMethod();

        order.processPayment(
                paymentMethod
        );

        Invoice invoice =
                new Invoice();

        invoice.printInvoice(order);

        System.out.println(
                "Payment Status: "
                        + order.getPaymentStatus()
        );

        System.out.println(
                "Final Total: "
                        + order.getTotal()
        );
    }

    private static Discount chooseDiscount() {

        Menu.printDiscountMenu();

        int choice =
                InputHelper.readInt(
                        scanner,
                        "Choice: ",
                        1,
                        4
                );

        switch (choice) {

            case 1:
                return new PercentageDiscount(
                        new BigDecimal("10")
                );

            case 2:
                return new FlatDiscount(
                        new BigDecimal("200")
                );

            case 3:
                return new BuyXGetYDiscount(
                        2,
                        1
                );

            default:
                return new PercentageDiscount(
                        BigDecimal.ZERO
                );
        }
    }

    private static PaymentMethod
    choosePaymentMethod() {

        Menu.printPaymentMenu();

        int choice =
                InputHelper.readInt(
                        scanner,
                        "Choice: ",
                        1,
                        3
                );

        switch (choice) {

            case 1:
                return new CardPayment();

            case 2:
                return new UpiPayment();

            default:
                return new CashOnDelivery();
        }
    }

    private static void saveCart(
            Cart cart) {

        try {

            CartPersistence.save(
                    cart,
                    "cart.dat"
            );

            System.out.println(
                    "Cart saved.");

        } catch (SaveLoadException e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    private static Cart loadCart() {

        try {

            Cart cart =
                    CartPersistence.load(
                            "cart.dat"
                    );

            System.out.println(
                    "Cart loaded."
            );

            return cart;

        } catch (SaveLoadException e) {

            System.out.println(
                    e.getMessage()
            );

            return new Cart();
        }
    }
}
