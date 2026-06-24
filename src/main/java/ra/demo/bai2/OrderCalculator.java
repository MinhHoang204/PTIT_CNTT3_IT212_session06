package ra.demo.bai2;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class OrderCalculator {
    private static final BigDecimal VAT_RATE =
            new BigDecimal("0.10");

    private static final BigDecimal GOLD_RATE =
            new BigDecimal("0.05");

    private static final BigDecimal PLATINUM_RATE =
            new BigDecimal("0.10");

    private static final BigDecimal BASE_SHIPPING =
            new BigDecimal("30000");

    private static final BigDecimal EXTRA_PER_KM =
            new BigDecimal("5000");

    public BigDecimal calculateTotal(Order order) {

        BigDecimal subtotal =
                calculateAfterProductDiscount(order);

        subtotal =
                applyCoupon(subtotal, order);

        subtotal =
                applyLoyaltyDiscount(subtotal, order);

        BigDecimal shipping =
                calculateShipping(subtotal,
                        order.getDistanceKm());

        BigDecimal vat =
                subtotal.multiply(VAT_RATE);

        return subtotal
                .add(shipping)
                .add(vat)
                .setScale(0, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateAfterProductDiscount(
            Order order) {

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : order.getItems()) {

            BigDecimal itemTotal =
                    item.getPrice()
                            .multiply(
                                    BigDecimal.valueOf(
                                            item.getQuantity()));

            BigDecimal discount =
                    itemTotal.multiply(
                            item.getDiscountRate());

            total =
                    total.add(
                            itemTotal.subtract(discount));
        }

        return total;
    }

    private BigDecimal applyCoupon(
            BigDecimal amount,
            Order order) {

        if (amount.compareTo(
                new BigDecimal("500000")) >= 0) {

            return amount.subtract(
                    order.getCouponAmount());
        }

        return amount;
    }

    private BigDecimal applyLoyaltyDiscount(
            BigDecimal amount,
            Order order) {

        if ("GOLD".equals(order.getMemberLevel())) {

            return amount.subtract(
                    amount.multiply(GOLD_RATE));
        }

        if ("PLATINUM".equals(order.getMemberLevel())) {

            return amount.subtract(
                    amount.multiply(PLATINUM_RATE));
        }

        return amount;
    }

    private BigDecimal calculateShipping(
            BigDecimal amount,
            int distanceKm) {

        if (amount.compareTo(
                new BigDecimal("1000000")) > 0) {

            return BigDecimal.ZERO;
        }

        if (distanceKm <= 10) {
            return BASE_SHIPPING;
        }

        int extraKm = distanceKm - 10;

        return BASE_SHIPPING.add(
                EXTRA_PER_KM.multiply(
                        BigDecimal.valueOf(extraKm)));
    }
}