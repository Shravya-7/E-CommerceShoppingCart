
package pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import cart.CartItem;

public class BuyXGetYDiscount implements Discount {

    private final int buyQuantity;
    private final int freeQuantity;

    public BuyXGetYDiscount(int buyQuantity, int freeQuantity) {

        if (buyQuantity <= 0 || freeQuantity <= 0) {
            throw new IllegalArgumentException("Invalid offer");
        }

        this.buyQuantity = buyQuantity;
        this.freeQuantity = freeQuantity;
    }

    @Override
    public BigDecimal calculateDiscount(List<CartItem> items) {

        BigDecimal totalDiscount = BigDecimal.ZERO;

        for (CartItem item : items) {

            int quantity = item.getQuantity();

            int freeItems = (quantity / (buyQuantity + freeQuantity))
                    * freeQuantity;

            if (freeItems > 0) {

                BigDecimal unitPrice = item.getLineTotal()
                        .divide(BigDecimal.valueOf(quantity),
                                2, RoundingMode.HALF_UP);

                BigDecimal discount = unitPrice.multiply(
                        BigDecimal.valueOf(freeItems));

                totalDiscount = totalDiscount.add(discount);
            }
        }

        return totalDiscount;
    }

    @Override
    public String getDescription() {
        return "Buy " + buyQuantity + " Get " + freeQuantity + " Free";
    }
}
