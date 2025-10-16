package com.example.pizzaproduct.Controller;

import com.example.pizzaproduct.enums.OrderStatus;
import com.example.pizzaproduct.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/orders")
@RequiredArgsConstructor
public class OrdersAdminController {
    private final OrderService orderService;
    @GetMapping
    public String listOrders(Model model) {
        model.addAttribute("orders" , orderService.getAllOrders());
        model.addAttribute("totalRevenue" , orderService.getTotalRevenue());
        model.addAttribute("deliveredCount" , orderService.getDeliveredCount());
        return "admin/orders";
    }
    @PostMapping("/update/{orderId}")
    public String updateOrderStatus(@PathVariable Long orderId, @RequestParam OrderStatus orderStatus) {
        orderService.updateOrderStatus(orderId, orderStatus);
        return "redirect:/admin/orders";
    }
}
