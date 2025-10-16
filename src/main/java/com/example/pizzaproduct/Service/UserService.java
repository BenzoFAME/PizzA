package com.example.pizzaproduct.Service;

import com.example.pizzaproduct.Model.User;
import com.example.pizzaproduct.ROLE.Role;
import com.example.pizzaproduct.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public void save(User user) {
        userRepository.save(user);
    }

    public void banUser(Long id){
        User user = userRepository.findById(id).orElseThrow(()->
                new RuntimeException("User not found"));

        if (user != null){
            if (user.isEnabled()){
                user.setEnabled(false);
                userRepository.save(user);
            }else {
                user.setEnabled(true);
            }
            userRepository.save(user);
        }
    }

    public void changeRole(User user , Role newRole){
        if (newRole == Role.ROLE_USER || newRole == Role.ROLE_ADMIN) {
            user.setRole(newRole);
            userRepository.save(user);
        }else {
            throw new RuntimeException("Invalid role");
        }
    }
    public void deleteProfileById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }
}
