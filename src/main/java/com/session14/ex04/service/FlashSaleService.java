package com.session14.ex04.service;

import com.session14.ex04.entity.Order;
import com.session14.ex04.entity.Product;
import com.session14.ex04.repository.OrderRepository;
import com.session14.ex04.repository.ProductRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleService {
    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Transactional
    public String buy(Long productId) {
        try {
            Product product = productRepo.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

            if (product.getStock() <= 0) {
                return "Hết hàng";
            }

            product.setStock(product.getStock() - 1);
            productRepo.saveAndFlush(product);
            double amount = product.getPrice() * 1;


            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(1);
            order.setTotalAmount(amount);
            order.setStatus("SUCCESS");

            orderRepo.save(order);
            return "Mua thành công";

        } catch (ObjectOptimisticLockingFailureException e) {
            return "Hệ thống đang bận, vui lòng thử lại sau";
        }
    }
}