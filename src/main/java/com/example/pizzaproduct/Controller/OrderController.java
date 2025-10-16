package com.example.pizzaproduct.Controller;

import com.example.pizzaproduct.Service.CartService;
import com.example.pizzaproduct.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    public String listOrders(Principal principal, Model model) {
        String email = principal.getName();
        model.addAttribute("orders", orderService.getOrdersForUser(email));
        return "orders";
    }
}
