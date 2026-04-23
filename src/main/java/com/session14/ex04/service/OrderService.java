package com.session14.ex04.service;

import com.session14.ex04.entity.Order;
import com.session14.ex04.entity.Product;
import com.session14.ex04.repository.OrderRepository;
import com.session14.ex04.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private ProductRepository productRepo;

    @Transactional
    public void cancelOrder(Long orderId) {
        if (orderId == null) {
            throw new RuntimeException("Order ID không được để trống");
        }

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại"));
        order.setStatus("CANCELLED");

        Long productId = order.getProductId();
        if (productId == null) {
            throw new RuntimeException("Đơn hàng không có productId");
        }

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        product.setStock(product.getStock() + order.getQuantity());
        orderRepo.save(order);
        productRepo.save(product);
    }

    @Transactional
    public String checkout(Long productId){
        Product product = productRepo.findById(productId).orElseThrow(()-> new RuntimeException("Product not found"));
        if(product.getStock()<=0) {
            throw new RuntimeException("Product out of stock");
        }
        product.setStock(product.getStock()-1);
        Order order = new Order();
        order.setProductId(productId);
        order.setQuantity(1);
        order.setStatus("PENDING");
        order.setCreatedAt(LocalDateTime.now());
        orderRepo.save(order);
        return "Checkout successful for product: " + product.getName();
    }

    @Transactional
    public String pay(Long orderId){
        Order order = orderRepo.findById(orderId).orElseThrow(()-> new RuntimeException("Order not found"));
        if(!order.getStatus().equals("PENDING")){
            throw new RuntimeException("Order is not in a payable state");
        }
        order.setStatus("PAID");
        orderRepo.save(order);
        return "Payment successful for order";
    }
}