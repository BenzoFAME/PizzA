package com.example.pizzaproduct.Controller;

import com.example.pizzaproduct.Model.Cart;
import com.example.pizzaproduct.Model.Order;
import com.example.pizzaproduct.Service.CartService;
import com.example.pizzaproduct.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    private final OrderService orderService;

    @GetMapping
    public String viewCart(Principal principal, Model model) {
        String email = principal.getName();
        Cart cart = cartService.getCartForUser(email);
        model.addAttribute("cart", cart.getItems());
        model.addAttribute("total", cartService.getCartTotal(email));
        return "cart";
    }

    @GetMapping("/add/{productId}")
    public String addToCart(@PathVariable Long productId, Principal principal) {
        String email = principal.getName();
        cartService.addItemToCart(email, productId, 1);
        return "redirect:/";
    }

    @GetMapping("/remove/{cartItemId}")
    public String removeFromCart(@PathVariable Long cartItemId, Principal principal) {
        String email = principal.getName();
        cartService.removeItemFromCart(email, cartItemId);
        return "redirect:/cart";
    }
    @GetMapping("/reduce/{productId}")
    public String reduceQuantity(@PathVariable Long productId, Principal principal) {
        String email = principal.getName();
        cartService.removeOneItemFromCart(email, productId);
        return "redirect:/cart";
    }
    @GetMapping("/clear")
    public String clearCart(Principal principal) {
        String email = principal.getName();
        cartService.clearCart(email);
        return "redirect:/cart";
    }
    @GetMapping("/checkout")
    public String checkout(Principal principal, RedirectAttributes redirectAttributes) {
        String email = principal.getName();
        Order order = orderService.createOrder(email);
        redirectAttributes.addFlashAttribute("message", "Заказ #" + order.getId() + " оплачен!");
        return "redirect:/orders";
    }
}

