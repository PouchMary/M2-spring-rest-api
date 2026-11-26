
package kh.edu.istad.b02m2restapi.controller;

import kh.edu.istad.b02m2restapi.model.User;
import kh.edu.istad.b02m2restapi.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    // Create User
    @PostMapping
    public User create(@RequestBody User user) {
        user.setIsActive(true);
        return userRepository.save(user);
    }

    // Get all Users
    @GetMapping
    public List<User> findAll() {
        return userRepository.findAll();
    }
}
