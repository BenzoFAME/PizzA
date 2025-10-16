package com.example.pizzaproduct.Service;

import com.example.pizzaproduct.Model.*;
import com.example.pizzaproduct.enums.OrderStatus;
import com.example.pizzaproduct.repository.OrderRepository;
import com.example.pizzaproduct.repository.UserRepository;
import com.example.pizzaproduct.Model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartService cartService;


    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository,
                        CartService cartService) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.cartService = cartService;
    }

    public Order createOrder(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("юзер не найден"));
        Cart cart = cartService.getCartForUser(email);
        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Карзина пуста");
        }
        Order order = new Order();
        order.setUser(user);

        double total = 0;

        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice());
            order.getOrderItems().add(orderItem);
            total += cartItem.getProduct().getPrice()*cartItem.getQuantity();
        }
        order.setTotalPrice(total);
        order.setOrderStatus(OrderStatus.PAID);

        Order savedOrder = orderRepository.save(order);
        cartService.clearCart(email);
        return savedOrder;
    }
    public List<Order> getOrdersForUser(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("не найден"));
        return orderRepository.findByUser(user);
    }
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    public Order updateOrderStatus(Long id, OrderStatus orderStatus) {
        Order order = orderRepository.findById(id).orElseThrow(()-> new RuntimeException("не найдено"));
        order.setOrderStatus(orderStatus);
        return orderRepository.save(order);
    }
    public double getTotalRevenue(){
        return orderRepository.findAll()
                .stream().filter(order -> order.getOrderStatus() == OrderStatus.DELIVERED)
                .mapToDouble(Order::getTotalPrice).sum();
    }
    public Long getDeliveredCount(){
        return orderRepository
                .findAll()
                .stream()
                .filter(order -> order.getOrderStatus() == OrderStatus.DELIVERED).count();
    }
}
