package uz.pdp.service;
import uz.pdp.model.Question;
import uz.pdp.model.Result;
import uz.pdp.util.LoggerUtil;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Scanner;

public class TestService {
    public static Result startTest(List<Question> questions) {
        Scanner sc = new Scanner(System.in);
        int correct = 0;
        Instant start = Instant.now();

        for (Question q : questions) {
            System.out.println("\nSavol: " + q.getText());
            System.out.println("a) " + q.getOptionA());
            System.out.println("b) " + q.getOptionB());
            System.out.println("c) " + q.getOptionC());
            System.out.println("d) " + q.getOptionD());

            System.out.print("Javobingiz (a/b/c/d): ");
            char ans = sc.nextLine().toLowerCase().charAt(0);

            if (ans == q.getCorrectAnswer()) {
                correct++;
            }
        }

        Instant end = Instant.now();
        Duration duration = Duration.between(start, end);
        double percentage = (correct * 100.0) / questions.size();

        Result result = new Result(correct, questions.size(), percentage, duration);
        LoggerUtil.info("Test yakunlandi. Natija: " + percentage + "%");

        return result;
    }
}
