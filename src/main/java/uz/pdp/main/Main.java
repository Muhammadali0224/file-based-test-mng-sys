package uz.pdp.main;


import uz.pdp.model.Question;
import uz.pdp.model.Result;
import uz.pdp.model.User;
import uz.pdp.service.FileService;
import uz.pdp.service.StatisticsService;
import uz.pdp.service.TestService;
import uz.pdp.util.LoggerUtil;

import java.util.*;

public class Main {
    private static List<Question> loadedQuestions = new ArrayList<>();
    private static List<User> users = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Test Tizimiga Xush Kelibsiz =====");
            System.out.println("1. Test faylini yuklash");
            System.out.println("2. Testni boshlash");
            System.out.println("3. Statistika ko‘rish");
            System.out.println("4. Chiqish");
            System.out.print("Tanlang: ");

            int choice = sc.nextInt();
            sc.nextLine(); // buffer tozalash

            switch (choice) {
                case 1:
                    System.out.print("Fayl yo‘lini kiriting: ");
                    String path = sc.nextLine();
                    loadedQuestions = FileService.loadQuestions(path);
                    break;
                case 2:
                    if (loadedQuestions.isEmpty()) {
                        System.out.println("Avval test faylini yuklang!");
                    } else {
                        System.out.print("Ismingizni kiriting: ");
                        String name = sc.nextLine();
                        User user = new User(name, "java_questions.txt");

                        Result result = TestService.startTest(loadedQuestions);
                        user.setResult(result);
                        users.add(user);


                        System.out.println("To‘g‘ri javoblar: " + result.getCorrectCount());
                        System.out.println("Foiz: " + result.getPercentage() + "%");
                        System.out.println("Vaqt: " + result.getTimeTaken().toSeconds() + " sec");
                        LoggerUtil.logResult(user.getName(),result.getCorrectCount(),result.getTotalQuestions());
                    }
                    break;
                case 3:
                    StatisticsService.showStatistics(users);
                    break;
                case 4:
                    System.out.println("Chiqmoqda...");
                    return;
            }
        }
    }
}
