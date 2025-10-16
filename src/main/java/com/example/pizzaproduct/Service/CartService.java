package com.example.pizzaproduct.Service;

import com.example.pizzaproduct.Model.Cart;
import com.example.pizzaproduct.Model.CartItem;
import com.example.pizzaproduct.Model.Product;
import com.example.pizzaproduct.repository.CartItemRepository;
import com.example.pizzaproduct.repository.CartRepository;
import com.example.pizzaproduct.repository.UserRepository;
import com.example.pizzaproduct.Model.User;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    private final CartRepository cartRepository;
    private final ProductService productService;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;

    public CartService(CartItemRepository cartItemRepository,
                       ProductService productService,
                       CartRepository cartRepository,
                       UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.productService = productService;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
    }

    public Cart getCartForUser(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
        return cartRepository.findByUser(user).orElseGet(()->{
            Cart newCart = new Cart();
            newCart.setUser(user);
            return cartRepository.save(newCart);
        });
    }

    public void addItemToCart(String email, Long id, int quantity) {
        Cart cart = getCartForUser(email);
        Product product = productService.findById(id);

        CartItem cartItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(id))
                .findFirst().orElse(null);

        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
            cartItemRepository.save(cartItem);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cart.getItems().add(newItem);
            cartItemRepository.save(newItem);
        }

        cartRepository.save(cart);
    }

    public void removeItemFromCart(String email, Long cartItemId) {
        Cart cart = getCartForUser(email);
        cart.getItems().removeIf(i -> i.getId().equals(cartItemId));
        cartItemRepository.deleteById(cartItemId);
        cartRepository.save(cart);
    }
    //Удаление по одному
    public void removeOneItemFromCart(String email, Long id) {
        Cart cart = getCartForUser(email);
        CartItem cartItem = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(id))
                .findFirst().orElseThrow(()->new RuntimeException("Item not found"));
        if (cartItem.getQuantity() > 1) {
            cartItem.setQuantity(cartItem.getQuantity() - 1);
            cartItemRepository.save(cartItem);
        }else {
            cart.getItems().remove(cartItem);
            cartItemRepository.save(cartItem);
        }
        cartRepository.save(cart);
    }

    public void clearCart(String email) {
        Cart cart = getCartForUser(email);
        cart.getItems().forEach(cartItemRepository::delete);
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    public double getCartTotal(String email) {
        Cart cart = getCartForUser(email);
        return cart.getItems()
                .stream()
                .mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity())
                .sum();
    }
}

