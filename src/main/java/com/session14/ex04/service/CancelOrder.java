package com.session14.ex04.service;

import com.session14.ex04.entity.Order;
import com.session14.ex04.entity.Product;
import com.session14.ex04.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class CancelOrder {
    public void cancelOrder(Long orderId) {
        SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Order order = session.find(Order.class, orderId);
            if (order == null) {
                throw new RuntimeException("Đơn hàng không tồn tại");
            }

            order.setStatus("CANCELLED");

            Product product = session.find(Product.class, order.getProductId());
            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }

            product.setStock(product.getStock() + order.getQuantity());

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
        } finally {
            session.close();
        }
    }
}