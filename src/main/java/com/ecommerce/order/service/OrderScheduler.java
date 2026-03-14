package com.ecommerce.order.service;

import com.ecommerce.order.model.OrderStatus;
import com.ecommerce.order.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OrderScheduler {
    private static final Logger log = LoggerFactory.getLogger(OrderScheduler.class);

    private final OrderRepository repository;

    public OrderScheduler(OrderRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedRate = 300000) // 5 minutes
    @Transactional
    public void autoProcessOrders() {
        var pending = repository.findByStatus(OrderStatus.PENDING);

        if (!pending.isEmpty()) {
            pending.forEach(o -> o.setStatus(OrderStatus.PROCESSING));
            repository.saveAll(pending);
            log.info("Cron Job :: Successfully processed {} orders to PROCESSING status.", pending.size());
        } else {
            log.debug("Cron Job :: No pending orders found to process.");
        }
    }
}
