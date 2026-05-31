package com.mathrecap.controller;

import com.mathrecap.model.AppUser;
import com.mathrecap.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/portal")
    public String portalSelect() {
        return "portal-select";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/login/student")
    public String studentLoginPage() {
        return "login-student";
    }

    @GetMapping("/login/parent")
    public String parentLoginPage() {
        return "login-parent";
    }

    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    @GetMapping("/signup/parent")
    public String parentSignupPage() {
        return "signup-parent";
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam String displayName,
                         @RequestParam(required = false) String avatar,
                         @RequestParam(required = false, defaultValue = "emoji") String avatarType,
                         @RequestParam(required = false) String imageUrl,
                         Model model) {

        if (userRepository.existsByUsernameAndRole(username, "PARENT")) {
            model.addAttribute("error", "This username is already taken by a parent account. Please choose a different one.");
            return "signup";
        }

        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "Username already exists");
            return "signup";
        }

        if (password.length() < 4) {
            model.addAttribute("error", "Password must be at least 4 characters");
            return "signup";
        }

        String finalAvatar = "emoji".equals(avatarType) ? avatar : imageUrl;
        if (finalAvatar == null || finalAvatar.isBlank()) {
            finalAvatar = "😊";
        }

        AppUser user = new AppUser(
                username,
                passwordEncoder.encode(password),
                displayName,
                finalAvatar,
                avatarType,
                "USER"
        );

        userRepository.save(user);
        return "redirect:/login/student?success";
    }

    @PostMapping("/signup/parent")
    public String parentSignup(@RequestParam String username,
                               @RequestParam String password,
                               @RequestParam String displayName,
                               Model model) {

        if (userRepository.existsByUsernameAndRole(username, "USER")) {
            model.addAttribute("error", "This username is already taken by a student account. Please choose a different one.");
            return "signup-parent";
        }

        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "Username already exists");
            return "signup-parent";
        }

        if (password.length() < 4) {
            model.addAttribute("error", "Password must be at least 4 characters");
            return "signup-parent";
        }

        AppUser user = new AppUser(
                username,
                passwordEncoder.encode(password),
                displayName,
                "👨‍👩‍👧",
                "emoji",
                "PARENT"
        );

        userRepository.save(user);
        return "redirect:/login/parent?success";
    }
}
