package com.example.pizzaproduct.Controller;

import com.example.pizzaproduct.Model.Product;
import com.example.pizzaproduct.Model.User;
import com.example.pizzaproduct.Service.ProductService;
import com.example.pizzaproduct.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {
    private final UserService userService;
    private final ProductService productService;

    /// Мой профиль :D-3
    @GetMapping
    public String myProfile(Principal principal, Model model) {
        User user = userService.findByEmail(principal.getName());
        if (user == null) {
            return "redirect:/login";
        }
        List<Product> products = productService.findByUser(user);
        model.addAttribute("user", user);
        model.addAttribute("products", products);
        model.addAttribute("isOwner" , true);
        return "profile/profile";
    }
    @GetMapping("/{id}")
    public String viewProfile(@PathVariable Long id, Model model, Principal principal) {
        User profileUser = userService.findById(id);
        if (profileUser == null) {
            return "redirect:/";
        }
        List<Product> products = productService.findByUser(profileUser);
        boolean isOwner = principal != null && profileUser.getEmail().equals(principal.getName());
        model.addAttribute("user", profileUser);
        model.addAttribute("products", products);
        model.addAttribute("isOwner" , isOwner);
        return "profile/profile";
    }
    @GetMapping("/edit")
    public String editProfile(Principal principal, Model model) {
        User user = userService.findByEmail(principal.getName());
        model.addAttribute("user", user);
        return "profile/edit";
    }
    @PostMapping("/edit")
    public String updateProfile(@RequestParam String firstName,
                                @RequestParam String lastName, @RequestParam("avatar") MultipartFile avatar,
                                Principal principal) throws IOException {
        User user = userService.findByEmail(principal.getName());
        user.setFirstName(firstName);
        user.setLastName(lastName);
        if (avatar != null && !avatar.isEmpty()) {
            user.setAvatar(avatar.getBytes());
        }
        userService.save(user);
        return "redirect:/profile";
    }
    @GetMapping("/avatar/{id}")
    public ResponseEntity<ByteArrayResource> getAvatar(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user == null || user.getAvatar() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(new ByteArrayResource(user.getAvatar()));
    }
}
