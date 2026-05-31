package com.mathrecap.controller;

import com.mathrecap.dto.AnswerResult;
import com.mathrecap.model.AppUser;
import com.mathrecap.model.Question;
import com.mathrecap.repository.UserRepository;
import com.mathrecap.service.QuizService;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class QuizController {

    private final QuizService quizService;
    private final UserRepository userRepository;

    public QuizController(QuizService quizService, UserRepository userRepository) {
        this.quizService = quizService;
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/lessons";
    }

    @GetMapping("/quiz")
    public String quizPage(@RequestParam(defaultValue = "0") int page, Model model, Authentication auth) {
        AppUser user = getUser(auth);
        Page<Question> questionsPage = quizService.getQuestionsPage(page);

        model.addAttribute("user", user);
        model.addAttribute("questions", questionsPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", questionsPage.getTotalPages());
        return "quiz";
    }

    @PostMapping("/answer")
    @ResponseBody
    public AnswerResult checkAnswer(@RequestParam Long questionId, @RequestParam String selectedAnswer) {
        return quizService.checkAnswer(questionId, selectedAnswer);
    }

    private AppUser getUser(Authentication auth) {
        if (auth == null) return null;
        return userRepository.findByUsername(auth.getName()).orElse(null);
    }
}
