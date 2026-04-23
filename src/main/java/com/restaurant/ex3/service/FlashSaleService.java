package com.restaurant.ex3.service;

import com.restaurant.ex3.entity.Order;
import com.restaurant.ex3.entity.Stock;
import com.restaurant.ex3.repository.OrderRepository;
import com.restaurant.ex3.repository.StockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FlashSaleService {
    private final StockRepository stockRepo;
    private final OrderRepository orderRepo;

    public FlashSaleService(StockRepository stockRepo, OrderRepository orderRepo) {
        this.stockRepo = stockRepo;
        this.orderRepo = orderRepo;
    }

    @Transactional
    public String buyNowOptimistic(Long stockId, String customerName) {
        try {
            Stock stock = stockRepo.findById(stockId);
            if (stock.getQuantity() <= 0) {
                return "Hết hàng";
            }

            int updated = stockRepo.updateStockOptimistic(stock.getId(), stock.getQuantity() - 1, stock.getVersion());
            if (updated == 0) {
                return "Hệ thống đang bận, vui lòng thử lại sau";
            }

            Order order = new Order();
            order.setCustomerName(customerName);
            order.setProductName(stock.getProductName());
            orderRepo.save(order);

            return "Đặt hàng thành công!";
        } catch (Exception e) {
            return "Có lỗi xảy ra, vui lòng thử lại";
        }
    }

    @Transactional
    public String buyNowPessimistic(Long stockId, String customerName) {
        try {
            Stock stock = stockRepo.findByIdForUpdate(stockId);
            if (stock.getQuantity() <= 0) {
                return "Hết hàng";
            }

            stockRepo.updateStockOptimistic(stock.getId(), stock.getQuantity() - 1, stock.getVersion());

            Order order = new Order();
            order.setCustomerName(customerName);
            order.setProductName(stock.getProductName());
            orderRepo.save(order);

            return "Đặt hàng thành công!";
        } catch (Exception e) {
            return "Hệ thống đang bận, vui lòng thử lại sau";
        }
    }
}
