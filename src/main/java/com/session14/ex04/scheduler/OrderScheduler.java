package com.session14.ex04.scheduler;

import com.session14.ex04.entity.Order;
import com.session14.ex04.entity.Product;
import com.session14.ex04.repository.OrderRepository;
import com.session14.ex04.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class OrderScheduler {
    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private ProductRepository productRepo;

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void releaseExpiredOrders() {
        List<Order> orders = orderRepo.findByStatusAndCreatedAtBefore("PENDING", LocalDateTime.now().minusSeconds(15));

        for (Order o : orders) {
            Product product = productRepo.findById(o.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
            if (product != null) {
                product.setStock(product.getStock() + o.getQuantity());
                productRepo.save(product);
            }
            o.setStatus("CANCELLED");
        }
    }
}
