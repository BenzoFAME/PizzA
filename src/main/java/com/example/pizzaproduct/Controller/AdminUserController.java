package com.example.pizzaproduct.Controller;

import com.example.pizzaproduct.Model.User;
import com.example.pizzaproduct.ROLE.Role;
import com.example.pizzaproduct.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }

    @PostMapping("/ban/{id}")
    public String banUser(@PathVariable Long id) {
        userService.banUser(id);
        return "redirect:/admin/users";
    }
    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteProfileById(id);
        return "redirect:/admin/users";
    }

    @PostMapping("/edit")
    public String updateRole(@RequestParam Long userId, @RequestParam Role role) {
        User user = userService.findById(userId);
        if (user != null) {
            userService.changeRole(user, role);
        }
        return "redirect:/admin/users";
    }
}

