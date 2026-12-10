
package order;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.UUID;

import cart.CartItem;
import pricing.Discount;
import payment.PaymentMethod;

public class Order {

    private final String orderId;
    private final List<CartItem> items;

    private final BigDecimal subtotal;
    private final BigDecimal discountAmount;
    private final BigDecimal tax;
    private final BigDecimal total;

    private final String discountDescription;

    private String paymentStatus;

    public Order(List<CartItem> items, Discount discount) {

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        this.orderId = UUID.randomUUID().toString().substring(0, 8);
        this.items = List.copyOf(items);

        this.subtotal = calculateSubtotal();

        BigDecimal discountValue = (discount == null)
                ? BigDecimal.ZERO
                : discount.calculateDiscount(this.items);

        if (discountValue == null ||
            discountValue.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid discount");
        }

        this.discountAmount = discountValue.min(subtotal);

        this.discountDescription = (discount == null)
                ? "No Discount"
                : discount.getDescription();

        this.tax = calculateTax();

        this.total = subtotal
                .subtract(discountAmount)
                .add(tax);

        this.paymentStatus = "PENDING";
    }

    private BigDecimal calculateSubtotal() {

        BigDecimal amount = BigDecimal.ZERO;

        for (CartItem item : items) {
            amount = amount.add(item.getLineTotal());
        }

        return amount;
    }

    private BigDecimal calculateTax() {

        BigDecimal totalTax = BigDecimal.ZERO;

        for (CartItem item : items) {

            BigDecimal lineTotal = item.getLineTotal();

            BigDecimal lineDiscount = discountAmount
                    .multiply(lineTotal)
                    .divide(subtotal, 8, RoundingMode.HALF_UP);

            BigDecimal taxableAmount = lineTotal.subtract(lineDiscount);

            BigDecimal rate = item.getProduct().getTaxRate();

            BigDecimal itemTax = taxableAmount
                    .multiply(rate)
                    .divide(new BigDecimal("100"), 2,
                            RoundingMode.HALF_UP);

            totalTax = totalTax.add(itemTax);
        }

        return totalTax;
        }
public boolean processPayment(PaymentMethod method) {

    if (method == null) {
        throw new IllegalArgumentException("Invalid payment method");
    }

    boolean success = method.pay(total);

    paymentStatus = success
            ? method.getPaymentStatus()
            : "FAILED";

    return success;
}


    public String getOrderId() {
        return orderId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public String getDiscountDescription() {
        return discountDescription;
    }

    public BigDecimal getTax() {
        return tax;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
}
