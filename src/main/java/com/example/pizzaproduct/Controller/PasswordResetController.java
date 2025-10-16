package com.example.pizzaproduct.Controller;

import com.example.pizzaproduct.Model.User;
import com.example.pizzaproduct.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reset")
@RequiredArgsConstructor
public class PasswordResetController {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public String showResetForm() {
        return "password/reset-form";
    }
    @PostMapping
    public String processReset(@RequestParam String email, Model model) {
        User user = userService.findByEmail(email);
        if (user == null) {
            model.addAttribute("error", "Invalid email");
            return "password/reset-form";
        }
        model.addAttribute("userId", user.getId());
        return "password/reset-confirm";
    }
    @PostMapping("/confirm")
    public String confirmReset(@RequestParam Long id,
                               @RequestParam String password,
                               @RequestParam String confirmPassword,
                               Model model) {
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match");
            model.addAttribute("userId", id);
            return "password/reset-confirm";
        }
        User user = userService.findById(id);
        if (user == null) {
            model.addAttribute("error", "User not found");
            return "password/reset-confirm";
        }
        user.setPassword(passwordEncoder.encode(password));
        userService.save(user);
        return "redirect:/login?resetSuccess";
    }


}
