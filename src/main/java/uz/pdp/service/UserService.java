package uz.pdp.service;


import uz.pdp.model.User;
import uz.pdp.util.LoggerUtil;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserService {
    public static void simulateParallelUsers(User[] users, Runnable testTask) {
        ExecutorService executor = Executors.newFixedThreadPool(users.length);
        for (User user : users) {
            executor.submit(() -> {
                LoggerUtil.info("Foydalanuvchi: " + user.getName() + " testni boshladi.");
                testTask.run();
                LoggerUtil.info("Foydalanuvchi: " + user.getName() + " testni tugatdi.");
            });
        }
        executor.shutdown();
    }
}
