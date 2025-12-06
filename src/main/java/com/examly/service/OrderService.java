package main.java.com.examly.service;

import main.java.com.examly.entity.Order;
import main.java.com.examly.entity.OrderItem;
import java.util.List;

public interface OrderService{

    boolean placeOrder(int cusid,int bookId,int quantity);
    List<Order> getOrderByCustomer(int customerId);
    Order getOrderById(int orderId);
}
