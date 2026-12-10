
package payment;

import java.math.BigDecimal;

public class PaymentTest {

    public static void main(String[] args) {

        PaymentMethod[] methods = {
            new CardPayment(),
            new UpiPayment(),
            new CashOnDelivery()
        };

        String[] expectedStatus = {
            "SUCCESS",
            "SUCCESS",
            "PAYMENT DUE ON DELIVERY"
        };

        BigDecimal amount = new BigDecimal("1500.00");

        for (int i = 0; i < methods.length; i++) {

            boolean result = methods[i].pay(amount);
            String status = methods[i].getPaymentStatus();

            if (!result || !expectedStatus[i].equals(status)) {
                throw new AssertionError("Payment test failed!");
            }

            System.out.println("TEST PASSED: " + status);
            System.out.println();
        }
// Test invalid payment amounts
for (PaymentMethod method : methods) {

    boolean zeroResult = method.pay(BigDecimal.ZERO);

    if (zeroResult) {
        throw new AssertionError("Zero amount should be rejected");
    }

    boolean negativeResult =
            method.pay(new BigDecimal("-100"));

    if (negativeResult) {
        throw new AssertionError("Negative amount should be rejected");
    }

    System.out.println("Invalid amount test passed: "
            + method.getClass().getSimpleName());
}
        System.out.println("All payment tests passed!");
    }
}
