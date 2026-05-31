package com.mathrecap.service;

import com.mathrecap.model.TestResult;
import com.mathrecap.repository.TestResultRepository;
import com.mathrecap.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final TestResultRepository testResultRepository;

    public AdminService(UserRepository userRepository, TestResultRepository testResultRepository) {
        this.userRepository = userRepository;
        this.testResultRepository = testResultRepository;
    }

    public long getTotalUsers() {
        return userRepository.count();
    }

    public long getTotalTestsCompleted() {
        return testResultRepository.count();
    }

    public double getAverageScore() {
        List<TestResult> allResults = testResultRepository.findAll();
        if (allResults.isEmpty()) return 0;
        return allResults.stream()
                .mapToDouble(TestResult::getPercentage)
                .average()
                .orElse(0);
    }

    public List<TestResult> getRecentResults(int limit) {
        return testResultRepository.findAll(
                PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "completedAt"))
        ).getContent();
    }
}
