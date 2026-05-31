package com.mathrecap.service;

import com.mathrecap.model.Badge;
import com.mathrecap.model.Test;
import com.mathrecap.model.TestResult;
import com.mathrecap.repository.BadgeRepository;
import com.mathrecap.repository.TestRepository;
import com.mathrecap.repository.TestResultRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BadgeService {

    private final BadgeRepository badgeRepository;
    private final TestResultRepository testResultRepository;
    private final TestRepository testRepository;

    public BadgeService(BadgeRepository badgeRepository, TestResultRepository testResultRepository,
                        TestRepository testRepository) {
        this.badgeRepository = badgeRepository;
        this.testResultRepository = testResultRepository;
        this.testRepository = testRepository;
    }

    public List<Badge> checkAndAwardBadges(Long userId, TestResult result) {
        List<Badge> newBadges = new ArrayList<>();
        List<TestResult> allResults = testResultRepository.findByUserId(userId);
        Test test = testRepository.findById(result.getTestId()).orElse(null);

        // First Steps - completed first test
        if (allResults.size() == 1) {
            awardBadgeIfNew(userId, "First Steps", "\uD83C\uDF1F", "Completed your first test!", newBadges);
        }

        // Quick Learner - 80%+ on an easy test
        if (test != null && test.getDifficulty() == Test.Difficulty.EASY && result.getPercentage() >= 80) {
            awardBadgeIfNew(userId, "Quick Learner", "⚡", "Scored 80%+ on an easy test", newBadges);
        }

        // Math Warrior - 80%+ on a medium test
        if (test != null && test.getDifficulty() == Test.Difficulty.MEDIUM && result.getPercentage() >= 80) {
            awardBadgeIfNew(userId, "Math Warrior", "⚔️", "Scored 80%+ on a medium test", newBadges);
        }

        // Math Genius - 80%+ on a hard test
        if (test != null && test.getDifficulty() == Test.Difficulty.HARD && result.getPercentage() >= 80) {
            awardBadgeIfNew(userId, "Math Genius", "\uD83E\uDDE0", "Scored 80%+ on a hard test", newBadges);
        }

        // Perfect Score - 100%
        if (result.getPercentage() == 100) {
            awardBadgeIfNew(userId, "Perfect Score", "\uD83D\uDCAF", "Achieved a perfect score!", newBadges);
        }

        // Hat Trick - completed 3 tests
        if (allResults.size() >= 3) {
            awardBadgeIfNew(userId, "Hat Trick", "\uD83C\uDFA9", "Completed 3 tests", newBadges);
        }

        // Unstoppable - completed all 12 tests
        List<Long> completedTestIds = allResults.stream()
                .map(TestResult::getTestId)
                .distinct()
                .collect(Collectors.toList());
        if (completedTestIds.size() >= 12) {
            awardBadgeIfNew(userId, "Unstoppable", "\uD83D\uDD25", "Completed all 12 tests!", newBadges);
        }

        // Algebra Pro - pass all 6 algebra tests
        List<Test> algebraTests = testRepository.findByCategoryOrderByNameAsc("algebra");
        if (!algebraTests.isEmpty()) {
            boolean allAlgebraPassed = algebraTests.stream().allMatch(t ->
                    allResults.stream().anyMatch(r -> r.getTestId().equals(t.getId()) && Boolean.TRUE.equals(r.getPassed()))
            );
            if (allAlgebraPassed && algebraTests.size() >= 6) {
                awardBadgeIfNew(userId, "Algebra Pro", "\uD83D\uDCCA", "Passed all 6 algebra tests", newBadges);
            }
        }

        // Trig Master - pass all 6 trig tests
        List<Test> trigTests = testRepository.findByCategoryOrderByNameAsc("trigonometry");
        if (!trigTests.isEmpty()) {
            boolean allTrigPassed = trigTests.stream().allMatch(t ->
                    allResults.stream().anyMatch(r -> r.getTestId().equals(t.getId()) && Boolean.TRUE.equals(r.getPassed()))
            );
            if (allTrigPassed && trigTests.size() >= 6) {
                awardBadgeIfNew(userId, "Trig Master", "\uD83D\uDCD0", "Passed all 6 trigonometry tests", newBadges);
            }
        }

        return newBadges;
    }

    private void awardBadgeIfNew(Long userId, String name, String emoji, String description, List<Badge> newBadges) {
        if (!badgeRepository.existsByUserIdAndBadgeName(userId, name)) {
            Badge badge = new Badge(userId, name, emoji, description);
            badgeRepository.save(badge);
            newBadges.add(badge);
        }
    }

    public List<Badge> getUserBadges(Long userId) {
        return badgeRepository.findByUserIdOrderByEarnedAtDesc(userId);
    }

    public List<BadgeDefinition> getAllBadgeDefinitions() {
        List<BadgeDefinition> definitions = new ArrayList<>();
        definitions.add(new BadgeDefinition("First Steps", "\uD83C\uDF1F", "Complete your first test"));
        definitions.add(new BadgeDefinition("Quick Learner", "⚡", "Score 80%+ on an easy test"));
        definitions.add(new BadgeDefinition("Math Warrior", "⚔️", "Score 80%+ on a medium test"));
        definitions.add(new BadgeDefinition("Math Genius", "\uD83E\uDDE0", "Score 80%+ on a hard test"));
        definitions.add(new BadgeDefinition("Perfect Score", "\uD83D\uDCAF", "Achieve a perfect 100% score"));
        definitions.add(new BadgeDefinition("Hat Trick", "\uD83C\uDFA9", "Complete 3 tests"));
        definitions.add(new BadgeDefinition("Unstoppable", "\uD83D\uDD25", "Complete all 12 tests"));
        definitions.add(new BadgeDefinition("Algebra Pro", "\uD83D\uDCCA", "Pass all 6 algebra tests"));
        definitions.add(new BadgeDefinition("Trig Master", "\uD83D\uDCD0", "Pass all 6 trigonometry tests"));
        return definitions;
    }

    public static class BadgeDefinition {
        private String name;
        private String emoji;
        private String description;

        public BadgeDefinition() {
        }

        public BadgeDefinition(String name, String emoji, String description) {
            this.name = name;
            this.emoji = emoji;
            this.description = description;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmoji() {
            return emoji;
        }

        public void setEmoji(String emoji) {
            this.emoji = emoji;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }
}
