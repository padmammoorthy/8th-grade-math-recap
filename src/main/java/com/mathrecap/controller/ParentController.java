package com.mathrecap.controller;

import com.mathrecap.model.AppUser;
import com.mathrecap.repository.UserRepository;
import com.mathrecap.service.ParentDashboardService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/parent")
public class ParentController {

    private final ParentDashboardService dashboardService;
    private final UserRepository userRepository;

    public ParentController(ParentDashboardService dashboardService, UserRepository userRepository) {
        this.dashboardService = dashboardService;
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public String parentDashboard(Model model, Authentication auth) {
        AppUser user = getUser(auth);

        long totalStudents = dashboardService.getTotalStudents();
        long totalTests = dashboardService.getTotalTestsTaken();
        double averageScore = dashboardService.getOverallAverageScore();
        double passRate = dashboardService.getOverallPassRate();
        List<Map<String, Object>> studentSummaries = dashboardService.getStudentSummaries();
        List<Map<String, Object>> recentActivity = dashboardService.getRecentActivity(15);

        model.addAttribute("user", user);
        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("totalTests", totalTests);
        model.addAttribute("averageScore", averageScore);
        model.addAttribute("passRate", passRate);
        model.addAttribute("students", studentSummaries);
        model.addAttribute("recentActivity", recentActivity);

        return "parent-dashboard";
    }

    private AppUser getUser(Authentication auth) {
        if (auth == null) return null;
        return userRepository.findByUsername(auth.getName()).orElse(null);
    }
}
