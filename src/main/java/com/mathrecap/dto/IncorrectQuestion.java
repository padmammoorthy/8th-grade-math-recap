package com.mathrecap.dto;

public class IncorrectQuestion {

    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String userAnswer;
    private String correctAnswer;
    private String hint;
    private String topic;

    public IncorrectQuestion() {
    }

    public IncorrectQuestion(String questionText, String optionA, String optionB, String optionC, String optionD,
                             String userAnswer, String correctAnswer, String hint, String topic) {
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.userAnswer = userAnswer;
        this.correctAnswer = correctAnswer;
        this.hint = hint;
        this.topic = topic;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getOptionA() {
        return optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public String getUserAnswer() {
        return userAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getHint() {
        return hint;
    }

    public String getTopic() {
        return topic;
    }

    public String getUserAnswerText() {
        if (userAnswer == null) return "";
        switch (userAnswer.toUpperCase()) {
            case "A": return optionA;
            case "B": return optionB;
            case "C": return optionC;
            case "D": return optionD;
            default: return userAnswer;
        }
    }

    public String getCorrectAnswerText() {
        if (correctAnswer == null) return "";
        switch (correctAnswer.toUpperCase()) {
            case "A": return optionA;
            case "B": return optionB;
            case "C": return optionC;
            case "D": return optionD;
            default: return correctAnswer;
        }
    }
}
