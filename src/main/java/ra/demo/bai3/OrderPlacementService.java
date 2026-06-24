package ra.demo.bai3;

import com.speedycart.order.dto.OrderPlacementResult;
import com.speedycart.order.exception.OutOfStockException;
import com.speedycart.order.exception.PaymentFailedException;
import com.speedycart.order.exception.ProductNotFoundException;
import com.speedycart.order.model.Order;
import com.speedycart.order.model.OrderItem;
import com.speedycart.order.model.Product;
import com.speedycart.order.repository.InventoryRepository;
import com.speedycart.order.repository.OrderRepository;
import com.speedycart.order.payment.PaymentGateway;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderPlacementService {
    private final InventoryRepository inventoryRepository;
    private final PaymentGateway paymentGateway;
    private final OrderRepository orderRepository;

    @Transactional(rollbackFor = Exception.class)
    public OrderPlacementResult placeOrder(Order order) {

        validateOrder(order);

        log.info(
                "Start processing order for customer={}",
                order.getCustomerId()
        );

        reserveInventory(order);

        processPayment(order);

        Order savedOrder = saveOrder(order);

        log.info(
                "Order saved successfully. orderId={}",
                savedOrder.getId()
        );

        return OrderPlacementResult.builder()
                .orderId(savedOrder.getId())
                .status("SUCCESS")
                .totalAmount(savedOrder.getTotalAmount())
                .message("Order placed successfully")
                .build();
    }

    private void validateOrder(Order order) {

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order must not be null");
        }

        if (order.getItems() == null ||
                order.getItems().isEmpty()) {

            throw new IllegalArgumentException(
                    "Order items must not be empty");
        }
    }

    private void reserveInventory(Order order) {

        for (OrderItem item : order.getItems()) {

            Product product =
                    inventoryRepository
                            .findById(item.getProductId())
                            .orElseThrow(() ->
                                    new ProductNotFoundException(
                                            "Product not found: "
                                                    + item.getProductId()));

            log.info(
                    "Checking stock productId={}",
                    item.getProductId());

            if (product.getStock() <
                    item.getQuantity()) {

                log.error(
                        "Out of stock productId={}",
                        item.getProductId());

                throw new OutOfStockException(
                        "Not enough stock");
            }

            product.setStock(
                    product.getStock()
                            - item.getQuantity());

            inventoryRepository.save(product);

            log.info(
                    "Inventory updated productId={}",
                    product.getId());
        }
    }

    private void processPayment(Order order) {

        try {

            paymentGateway.charge(
                    order.getCustomerId(),
                    order.getTotalAmount());

            log.info(
                    "Payment success customerId={}",
                    order.getCustomerId());

        } catch (Exception ex) {

            log.error(
                    "Payment failed customerId={}",
                    order.getCustomerId(),
                    ex);

            throw new PaymentFailedException(
                    "Payment failed", ex);
        }
    }

    private Order saveOrder(Order order) {

        return orderRepository.save(order);
    }
}
