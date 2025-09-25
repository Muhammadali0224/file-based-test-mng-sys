package uz.pdp.service;

import uz.pdp.model.User;

import java.util.Comparator;
import java.util.List;

public class StatisticsService {
    public static void showStatistics(List<User> users) {
        System.out.println("\n===== Statistika =====");

        users.stream()
                .filter(u -> u.getResult() != null)
                .max(Comparator.comparingDouble(u -> u.getResult().getPercentage()))
                .ifPresent(u -> System.out.println("Eng yuqori ball: " + u.getName() + " - " + u.getResult().getPercentage() + "%"));

        users.stream()
                .map(User::getSourceFile)
                .reduce((f1, f2) -> f1.equals(f2) ? f1 : f1)
                .ifPresent(f -> System.out.println("Eng ko‘p ishlatilgan fayl: " + f));

        users.stream()
                .filter(u -> u.getResult() != null)
                .mapToLong(u -> u.getResult().getTimeTaken().toSeconds())
                .average()
                .ifPresent(avg -> System.out.println("O‘rtacha vaqt: " + avg + " sec"));
    }
}
