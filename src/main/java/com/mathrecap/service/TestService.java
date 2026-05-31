package com.mathrecap.service;

import com.mathrecap.model.Test;
import com.mathrecap.model.TestQuestion;
import com.mathrecap.model.TestResult;
import com.mathrecap.repository.TestQuestionRepository;
import com.mathrecap.repository.TestRepository;
import com.mathrecap.repository.TestResultRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TestService {

    private static final int QUESTIONS_PER_PAGE = 10;

    private final TestRepository testRepository;
    private final TestQuestionRepository testQuestionRepository;
    private final TestResultRepository testResultRepository;

    public TestService(TestRepository testRepository, TestQuestionRepository testQuestionRepository,
                       TestResultRepository testResultRepository) {
        this.testRepository = testRepository;
        this.testQuestionRepository = testQuestionRepository;
        this.testResultRepository = testResultRepository;
    }

    public List<Test> getTestsByCategory(String category) {
        return testRepository.findByCategoryOrderByNameAsc(category);
    }

    public Optional<Test> getTestById(Long id) {
        return testRepository.findById(id);
    }

    public Page<TestQuestion> getTestQuestionsPage(Long testId, int page) {
        return testQuestionRepository.findByTestIdOrderByIdAsc(testId, PageRequest.of(page, QUESTIONS_PER_PAGE));
    }

    public List<TestQuestion> getAllTestQuestions(Long testId) {
        return testQuestionRepository.findByTestIdOrderByIdAsc(testId);
    }

    public long getQuestionCount(Long testId) {
        return testQuestionRepository.countByTestId(testId);
    }

    public int getTotalPages(Long testId) {
        long count = getQuestionCount(testId);
        return (int) Math.ceil((double) count / QUESTIONS_PER_PAGE);
    }

    public TestResult gradeAndSaveTest(Long userId, Long testId, Map<Long, String> answers) {
        List<TestQuestion> questions = getAllTestQuestions(testId);
        int score = 0;

        for (TestQuestion question : questions) {
            String userAnswer = answers.get(question.getId());
            if (userAnswer != null && userAnswer.equalsIgnoreCase(question.getCorrectAnswer())) {
                score++;
            }
        }

        int totalQuestions = questions.size();
        boolean passed = totalQuestions > 0 && ((double) score / totalQuestions) >= 0.7;

        TestResult result = new TestResult(userId, testId, score, totalQuestions, passed);
        return testResultRepository.save(result);
    }

    public List<TestResult> getUserResults(Long userId) {
        return testResultRepository.findByUserIdOrderByCompletedAtDesc(userId);
    }

    public Optional<TestResult> getLatestResult(Long userId, Long testId) {
        return testResultRepository.findTopByUserIdAndTestIdOrderByCompletedAtDesc(userId, testId);
    }
}
