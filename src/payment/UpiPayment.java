
package payment;

import java.math.BigDecimal;

public class UpiPayment implements PaymentMethod {

    @Override
    public boolean pay(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid payment amount!");
            return false;
        }

        System.out.println("UPI payment successful!");
        System.out.println("Amount paid: Rs. " + amount);

        return true;
    }

    @Override
    public String getPaymentStatus() {
        return "SUCCESS";
    }
}