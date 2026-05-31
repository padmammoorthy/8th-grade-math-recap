package com.mathrecap.controller;

import com.mathrecap.model.AppUser;
import com.mathrecap.model.TestResult;
import com.mathrecap.repository.UserRepository;
import com.mathrecap.service.AdminService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AdminController {

    private final AdminService adminService;
    private final UserRepository userRepository;

    public AdminController(AdminService adminService, UserRepository userRepository) {
        this.adminService = adminService;
        this.userRepository = userRepository;
    }

    @GetMapping("/admin")
    public String adminPage(Model model, Authentication auth) {
        AppUser user = getUser(auth);

        long totalUsers = adminService.getTotalUsers();
        long totalTests = adminService.getTotalTestsCompleted();
        double averageScore = adminService.getAverageScore();
        List<TestResult> recentResults = adminService.getRecentResults(10);

        model.addAttribute("user", user);
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalTests", totalTests);
        model.addAttribute("averageScore", averageScore);
        model.addAttribute("recentResults", recentResults);
        return "admin";
    }

    private AppUser getUser(Authentication auth) {
        if (auth == null) return null;
        return userRepository.findByUsername(auth.getName()).orElse(null);
    }
}
