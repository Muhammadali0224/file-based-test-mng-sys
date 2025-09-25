package uz.pdp.model;


import java.time.Duration;

public class Result {
    private int correctCount;
    private int totalQuestions;
    private double percentage;
    private Duration timeTaken;

    public Result(int correctCount, int totalQuestions, double percentage, Duration timeTaken) {
        this.correctCount = correctCount;
        this.totalQuestions = totalQuestions;
        this.percentage = percentage;
        this.timeTaken = timeTaken;
    }

    public int getCorrectCount() { return correctCount; }
    public int getTotalQuestions() { return totalQuestions; }
    public double getPercentage() { return percentage; }
    public Duration getTimeTaken() { return timeTaken; }
}

