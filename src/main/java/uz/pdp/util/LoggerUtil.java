package uz.pdp.util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerUtil {
    private static final String LOG_FILE = "test-system.log";

    public static void info(String msg) {
        write("[INFO " + LocalDateTime.now() + "] " + msg);
    }

    public static void error(String msg) {
        write("[ERROR " + LocalDateTime.now() + "] " + msg);
    }

    private static void write(String msg) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            fw.write(msg + "\n");
        } catch (IOException e) {
            System.err.println("Log yozishda xatolik: " + e.getMessage());
        }
        System.out.println(msg);
    }
    public static void logResult(String username, int score, int total) {
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write("[" + LocalDateTime.now() + "] "
                    + "User: " + username
                    + " | Score: " + score + "/" + total
                    + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Log yozishda xatolik: " + e.getMessage());
        }
    }
}
