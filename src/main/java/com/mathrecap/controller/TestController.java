package com.mathrecap.controller;

import com.mathrecap.dto.IncorrectQuestion;
import com.mathrecap.model.*;
import com.mathrecap.repository.UserRepository;
import com.mathrecap.service.BadgeService;
import com.mathrecap.service.TestService;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class TestController {

    private final TestService testService;
    private final BadgeService badgeService;
    private final UserRepository userRepository;

    public TestController(TestService testService, BadgeService badgeService, UserRepository userRepository) {
        this.testService = testService;
        this.badgeService = badgeService;
        this.userRepository = userRepository;
    }

    @GetMapping("/tests")
    public String testsPage(Model model, Authentication auth) {
        AppUser user = getUser(auth);
        List<Test> algebraTests = testService.getTestsByCategory("algebra");
        List<Test> trigTests = testService.getTestsByCategory("trigonometry");

        model.addAttribute("user", user);
        model.addAttribute("algebraTests", algebraTests);
        model.addAttribute("trigTests", trigTests);
        return "tests";
    }

    @GetMapping("/tests/{id}")
    public String takeTest(@PathVariable Long id,
                           @RequestParam(defaultValue = "0") int page,
                           Model model, Authentication auth, HttpSession session) {
        AppUser user = getUser(auth);
        Test test = testService.getTestById(id)
                .orElseThrow(() -> new RuntimeException("Test not found: " + id));

        Page<TestQuestion> questionsPage = testService.getTestQuestionsPage(id, page);
        int totalPages = testService.getTotalPages(id);

        @SuppressWarnings("unchecked")
        Map<Long, String> sessionAnswers = (Map<Long, String>) session.getAttribute("testAnswers_" + id);
        if (sessionAnswers == null) {
            sessionAnswers = new HashMap<>();
        }

        model.addAttribute("user", user);
        model.addAttribute("test", test);
        model.addAttribute("questions", questionsPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("sessionAnswers", sessionAnswers);
        return "take-test";
    }

    @PostMapping("/tests/{id}/save-answers")
    public String saveAnswers(@PathVariable Long id,
                              @RequestParam Map<String, String> allParams,
                              @RequestParam(required = false) String action,
                              @RequestParam(defaultValue = "0") int currentPage,
                              Model model, Authentication auth, HttpSession session) {
        AppUser user = getUser(auth);

        @SuppressWarnings("unchecked")
        Map<Long, String> sessionAnswers = (Map<Long, String>) session.getAttribute("testAnswers_" + id);
        if (sessionAnswers == null) {
            sessionAnswers = new HashMap<>();
        }

        // Save current page answers
        for (Map.Entry<String, String> entry : allParams.entrySet()) {
            if (entry.getKey().startsWith("answer_")) {
                try {
                    Long questionId = Long.parseLong(entry.getKey().substring(7));
                    sessionAnswers.put(questionId, entry.getValue());
                } catch (NumberFormatException ignored) {
                }
            }
        }
        session.setAttribute("testAnswers_" + id, sessionAnswers);

        if ("submit".equals(action)) {
            // Grade the test
            TestResult result = testService.gradeAndSaveTest(user.getId(), id, sessionAnswers);

            // Check badges
            List<Badge> newBadges = badgeService.checkAndAwardBadges(user.getId(), result);
            session.setAttribute("newBadges_" + id, newBadges);

            // Build incorrect questions list
            List<TestQuestion> allQuestions = testService.getAllTestQuestions(id);
            List<IncorrectQuestion> incorrectQuestions = new ArrayList<>();
            for (TestQuestion q : allQuestions) {
                String userAnswer = sessionAnswers.get(q.getId());
                if (userAnswer == null || !userAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {
                    incorrectQuestions.add(new IncorrectQuestion(
                            q.getQuestionText(), q.getOptionA(), q.getOptionB(),
                            q.getOptionC(), q.getOptionD(),
                            userAnswer != null ? userAnswer : "",
                            q.getCorrectAnswer(), q.getHint(), q.getTopic()
                    ));
                }
            }
            session.setAttribute("incorrectQuestions_" + id, incorrectQuestions);

            // Clear test answers from session
            session.removeAttribute("testAnswers_" + id);

            return "redirect:/tests/" + id + "/result";
        } else if ("prev".equals(action)) {
            return "redirect:/tests/" + id + "?page=" + (currentPage - 1);
        } else {
            // next
            return "redirect:/tests/" + id + "?page=" + (currentPage + 1);
        }
    }

    @GetMapping("/tests/{id}/result")
    public String testResult(@PathVariable Long id, Model model, Authentication auth, HttpSession session) {
        AppUser user = getUser(auth);
        Test test = testService.getTestById(id)
                .orElseThrow(() -> new RuntimeException("Test not found: " + id));

        TestResult result = testService.getLatestResult(user.getId(), id)
                .orElseThrow(() -> new RuntimeException("No result found"));

        @SuppressWarnings("unchecked")
        List<Badge> newBadges = (List<Badge>) session.getAttribute("newBadges_" + id);
        if (newBadges == null) newBadges = new ArrayList<>();

        @SuppressWarnings("unchecked")
        List<IncorrectQuestion> incorrectQuestions = (List<IncorrectQuestion>) session.getAttribute("incorrectQuestions_" + id);
        if (incorrectQuestions == null) incorrectQuestions = new ArrayList<>();

        model.addAttribute("user", user);
        model.addAttribute("test", test);
        model.addAttribute("result", result);
        model.addAttribute("newBadges", newBadges);
        model.addAttribute("incorrectQuestions", incorrectQuestions);
        return "test-result";
    }

    @GetMapping("/badges")
    public String badgesPage(Model model, Authentication auth) {
        AppUser user = getUser(auth);
        List<Badge> userBadges = badgeService.getUserBadges(user.getId());
        List<BadgeService.BadgeDefinition> allBadges = badgeService.getAllBadgeDefinitions();

        model.addAttribute("user", user);
        model.addAttribute("userBadges", userBadges);
        model.addAttribute("allBadges", allBadges);
        return "badges";
    }

    private AppUser getUser(Authentication auth) {
        if (auth == null) return null;
        return userRepository.findByUsername(auth.getName()).orElse(null);
    }
}
