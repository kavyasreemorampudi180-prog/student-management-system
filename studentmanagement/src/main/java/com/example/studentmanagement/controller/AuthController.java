package com.example.studentmanagement.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.studentmanagement.model.Users;
import com.example.studentmanagement.repository.UsersRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Controller
public class AuthController {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UsersRepository usersRepository,
                          PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // LOGIN PAGE
    // =========================
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // =========================
    // REGISTER PAGE
    // =========================
    @GetMapping("/register")
    public String showRegister() {
        return "register";
    }

    // =========================
    // REGISTER USER
    // =========================
    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String password,
                               Model model) {

        // check if user already exists
        if (usersRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error", "User already exists");
            return "register";
        }

        Users user = new Users();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));

        // default values
        user.setRole("USER");
        user.setActive(true);

        usersRepository.save(user);

        return "redirect:/login";
    }

   
}