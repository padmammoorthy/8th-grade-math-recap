package com.mathrecap.controller;

import com.mathrecap.model.AppUser;
import com.mathrecap.model.LessonContent;
import com.mathrecap.repository.UserRepository;
import com.mathrecap.service.LessonContentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
public class LessonController {

    private static final int PAGE_SIZE = 12;

    private final LessonContentService lessonContentService;
    private final UserRepository userRepository;

    public LessonController(LessonContentService lessonContentService, UserRepository userRepository) {
        this.lessonContentService = lessonContentService;
        this.userRepository = userRepository;
    }

    @GetMapping("/lessons")
    public String lessonsPage(@RequestParam(defaultValue = "0") int page, Model model, Authentication auth) {
        AppUser user = getUser(auth);
        List<LessonContent> allLessons = lessonContentService.getAllLessons();
        Map<String, List<LessonContent>> lessonsByChapter = lessonContentService.getLessonsByChapter();

        int totalPages = (int) Math.ceil((double) allLessons.size() / PAGE_SIZE);
        int start = page * PAGE_SIZE;
        int end = Math.min(start + PAGE_SIZE, allLessons.size());

        List<LessonContent> pageLessons = allLessons.subList(start, end);

        model.addAttribute("user", user);
        model.addAttribute("lessons", pageLessons);
        model.addAttribute("allLessons", allLessons);
        model.addAttribute("lessonsByChapter", lessonsByChapter);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        return "lessons";
    }

    @GetMapping("/lessons/{slug}")
    public String lessonDetail(@PathVariable String slug, Model model, Authentication auth) {
        AppUser user = getUser(auth);
        LessonContent lesson = lessonContentService.getLessonBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + slug));

        List<LessonContent> allLessons = lessonContentService.getAllLessons();
        Map<String, List<LessonContent>> lessonsByChapter = lessonContentService.getLessonsByChapter();

        model.addAttribute("user", user);
        model.addAttribute("lesson", lesson);
        model.addAttribute("allLessons", allLessons);
        model.addAttribute("lessonsByChapter", lessonsByChapter);
        return "lesson-detail";
    }

    private AppUser getUser(Authentication auth) {
        if (auth == null) return null;
        return userRepository.findByUsername(auth.getName()).orElse(null);
    }
}
