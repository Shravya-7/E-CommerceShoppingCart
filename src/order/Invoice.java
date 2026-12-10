
package order;

import java.math.BigDecimal;
import cart.CartItem;

public class Invoice {

    public void printInvoice(Order order) {

        if (order == null) {
            throw new IllegalArgumentException("Invalid order");
        }

        System.out.println("\n======================================");
        System.out.println("              INVOICE");
        System.out.println("======================================");

        System.out.println("Order ID: " + order.getOrderId());

        System.out.println("--------------------------------------");
        System.out.printf("%-18s %5s %12s%n",
                "Product", "Qty", "Amount");
        System.out.println("--------------------------------------");

        for (CartItem item : order.getItems()) {

            System.out.printf("%-18s %5d %12s%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    format(item.getLineTotal()));
        }

        System.out.println("--------------------------------------");

        System.out.println("Subtotal: Rs. " +
                format(order.getSubtotal()));

        System.out.println("Discount: " +
                order.getDiscountDescription());

        System.out.println("Discount Amount: Rs. " +
                format(order.getDiscountAmount()));

        System.out.println("Tax: Rs. " +
                format(order.getTax()));

        System.out.println("--------------------------------------");

        System.out.println("FINAL TOTAL: Rs. " +
                format(order.getTotal()));

        System.out.println("Payment Status: " +
                order.getPaymentStatus());

        System.out.println("======================================");
        System.out.println("           THANK YOU!");
        System.out.println("======================================");
    }

    private String format(BigDecimal amount) {
        return String.format("%,.2f", amount);
    }
}
