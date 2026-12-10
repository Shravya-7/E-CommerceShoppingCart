
package payment;

import java.math.BigDecimal;

public class CashOnDelivery implements PaymentMethod {

    @Override
    public boolean pay(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid payment amount!");
            return false;
        }

        System.out.println("Cash on Delivery selected!");
        System.out.println("Amount payable: Rs. " + amount);
        System.out.println("Payment will be collected upon delivery.");

        return true;
    }

    @Override
    public String getPaymentStatus() {
        return "PAYMENT DUE ON DELIVERY";
    }
}
