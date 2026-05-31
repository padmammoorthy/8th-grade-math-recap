package com.mathrecap.service;

import com.mathrecap.model.AppUser;
import com.mathrecap.model.Badge;
import com.mathrecap.model.Test;
import com.mathrecap.model.TestResult;
import com.mathrecap.repository.BadgeRepository;
import com.mathrecap.repository.TestRepository;
import com.mathrecap.repository.TestResultRepository;
import com.mathrecap.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ParentDashboardService {

    private final UserRepository userRepository;
    private final TestResultRepository testResultRepository;
    private final TestRepository testRepository;
    private final BadgeRepository badgeRepository;

    public ParentDashboardService(UserRepository userRepository,
                                   TestResultRepository testResultRepository,
                                   TestRepository testRepository,
                                   BadgeRepository badgeRepository) {
        this.userRepository = userRepository;
        this.testResultRepository = testResultRepository;
        this.testRepository = testRepository;
        this.badgeRepository = badgeRepository;
    }

    public long getTotalStudents() {
        return userRepository.findAll().stream()
                .filter(u -> "USER".equals(u.getRole()))
                .count();
    }

    public long getTotalTestsTaken() {
        return testResultRepository.count();
    }

    public double getOverallAverageScore() {
        List<TestResult> allResults = testResultRepository.findAll();
        if (allResults.isEmpty()) return 0;
        return allResults.stream()
                .mapToDouble(TestResult::getPercentage)
                .average()
                .orElse(0);
    }

    public double getOverallPassRate() {
        List<TestResult> allResults = testResultRepository.findAll();
        if (allResults.isEmpty()) return 0;
        long passed = allResults.stream().filter(r -> Boolean.TRUE.equals(r.getPassed())).count();
        return (passed * 100.0) / allResults.size();
    }

    public List<Map<String, Object>> getStudentSummaries() {
        List<AppUser> students = userRepository.findAll().stream()
                .filter(u -> "USER".equals(u.getRole()))
                .collect(Collectors.toList());

        List<Map<String, Object>> summaries = new ArrayList<>();

        for (AppUser student : students) {
            Map<String, Object> summary = new LinkedHashMap<>();
            summary.put("id", student.getId());
            summary.put("displayName", student.getDisplayName());
            summary.put("username", student.getUsername());
            summary.put("avatar", student.getAvatar());
            summary.put("avatarType", student.getAvatarType());
            summary.put("joinedAt", student.getCreatedAt());

            List<TestResult> results = testResultRepository.findByUserIdOrderByCompletedAtDesc(student.getId());
            summary.put("testsCompleted", results.size());

            if (!results.isEmpty()) {
                double avgScore = results.stream()
                        .mapToDouble(TestResult::getPercentage)
                        .average()
                        .orElse(0);
                long passedCount = results.stream()
                        .filter(r -> Boolean.TRUE.equals(r.getPassed()))
                        .count();
                double passRate = (passedCount * 100.0) / results.size();

                summary.put("averageScore", Math.round(avgScore * 10.0) / 10.0);
                summary.put("passRate", Math.round(passRate * 10.0) / 10.0);
                summary.put("lastActivity", results.get(0).getCompletedAt());
            } else {
                summary.put("averageScore", 0.0);
                summary.put("passRate", 0.0);
                summary.put("lastActivity", null);
            }

            List<Badge> badges = badgeRepository.findByUserIdOrderByEarnedAtDesc(student.getId());
            summary.put("badgeCount", badges.size());

            summaries.add(summary);
        }

        // Sort by most recent activity first
        summaries.sort((a, b) -> {
            LocalDateTime actA = (LocalDateTime) a.get("lastActivity");
            LocalDateTime actB = (LocalDateTime) b.get("lastActivity");
            if (actA == null && actB == null) return 0;
            if (actA == null) return 1;
            if (actB == null) return -1;
            return actB.compareTo(actA);
        });

        return summaries;
    }

    public List<Map<String, Object>> getRecentActivity(int limit) {
        List<TestResult> recentResults = testResultRepository.findAll().stream()
                .sorted(Comparator.comparing(TestResult::getCompletedAt).reversed())
                .limit(limit)
                .collect(Collectors.toList());

        List<Map<String, Object>> activities = new ArrayList<>();

        for (TestResult result : recentResults) {
            Map<String, Object> activity = new LinkedHashMap<>();
            activity.put("result", result);

            userRepository.findById(result.getUserId()).ifPresent(user -> {
                activity.put("studentName", user.getDisplayName());
                activity.put("avatar", user.getAvatar());
                activity.put("avatarType", user.getAvatarType());
            });

            testRepository.findById(result.getTestId()).ifPresent(test -> {
                activity.put("testName", test.getName());
                activity.put("category", test.getCategory());
                activity.put("difficulty", test.getDifficulty().name());
            });

            activities.add(activity);
        }

        return activities;
    }
}
