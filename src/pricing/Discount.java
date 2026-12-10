package pricing;

import java.math.BigDecimal;
import java.util.List;
import cart.CartItem;

public interface Discount {

    BigDecimal calculateDiscount(List<CartItem> items);

    String getDescription();
}