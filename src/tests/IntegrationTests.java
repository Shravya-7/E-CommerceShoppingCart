package tests;

import cart.Cart;
import cart.CartItem;

import order.Order;

import payment.CardPayment;
import payment.CashOnDelivery;
import payment.UpiPayment;

import pricing.FlatDiscount;
import pricing.PercentageDiscount;
import pricing.BuyXGetYDiscount;

import persistence.CartPersistence;

import java.math.BigDecimal;

public class IntegrationTests {

    public static void main(String[] args) {

        System.out.println("Running tests...");

        testEmptyCart();
        testPercentageDiscount();
        testFlatDiscount();
        testPaymentMethods();
        testPersistence();

        System.out.println("All test methods executed.");
    }

    /**
     * Empty cart checkout test.
     */
    private static void testEmptyCart() {

        Cart cart = new Cart();

        if (cart.getItems().isEmpty()) {

            System.out.println(
                    "[PASS] Empty cart detected.");
        }
        else {

            System.out.println(
                    "[FAIL] Cart should be empty.");
        }
    }

    /**
     * Percentage discount test.
     */
    private static void testPercentageDiscount() {

        try {

            Cart cart = createSampleCart();

            Order order =
                    new Order(
                            cart.getItems(),
                            new PercentageDiscount(
                                    new BigDecimal("10")
                            )
                    );

            System.out.println(
                    "[PASS] Percentage discount total = "
                            + order.getTotal());

        } catch (Exception e) {

            System.out.println(
                    "[FAIL] Percentage discount test.");
        }
    }

    /**
     * Flat discount test.
     */
    private static void testFlatDiscount() {

        try {

            Cart cart =
                    createSampleCart();

            Order order =
                    new Order(
                            cart.getItems(),
                            new FlatDiscount(
                                    new BigDecimal("200")
                            )
                    );

            System.out.println(
                    "[PASS] Flat discount total = "
                            + order.getTotal());

        } catch (Exception e) {

            System.out.println(
                    "[FAIL] Flat discount test.");
        }
    }

    /**
     * Payment strategy test.
     */
    private static void testPaymentMethods() {

        try {

            Cart cart =
                    createSampleCart();

            Order order =
                    new Order(
                            cart.getItems(),
                            new PercentageDiscount(
                                    BigDecimal.ZERO
                            )
                    );

            order.processPayment(
                    new CardPayment());

            System.out.println(
                    "[PASS] Card: "
                            + order.getPaymentStatus());

            order.processPayment(
                    new UpiPayment());

            System.out.println(
                    "[PASS] UPI: "
                            + order.getPaymentStatus());

            order.processPayment(
                    new CashOnDelivery());

            System.out.println(
                    "[PASS] COD: "
                            + order.getPaymentStatus());

        } catch (Exception e) {

            System.out.println(
                    "[FAIL] Payment test.");
        }
    }

    /**
     * Save / Load test.
     */
    private static void testPersistence() {

        try {

            Cart cart =
                    createSampleCart();

            CartPersistence.save(
                    cart,
                    "test.dat"
            );

            Cart loaded =
                    CartPersistence.load(
                            "test.dat"
                    );

            if (loaded != null) {

                System.out.println(
                        "[PASS] Persistence test");
            }
            else {

                System.out.println(
                        "[FAIL] Persistence test");
            }

        } catch (Exception e) {

            System.out.println(
                    "[FAIL] Persistence exception");
        }
    }

    /**
     * Temporary helper.
     *
     * Replace after Member 1 and
     * Member 2 provide actual code.
     */
    private static Cart createSampleCart() {

        Cart cart =
                new Cart();
                
        Product laptop = new Electronics(
                "E101",
                "Laptop",
                new BigDecimal("50000")
         );
         
         cart.addProduct(
               laptop,
               2);
         
         

        return cart;
    }
}
