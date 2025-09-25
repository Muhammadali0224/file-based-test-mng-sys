package uz.pdp.service;

import uz.pdp.model.Question;
import uz.pdp.util.LoggerUtil;

import java.io.*;
import java.util.*;

public class FileService {
    public static List<Question> loadQuestions(String filePath) {
        List<Question> questions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.lines().forEach(line -> {
                String[] parts = line.split(";");
                if (parts.length == 6) {
                    questions.add(new Question(
                            parts[0], parts[1], parts[2], parts[3], parts[4],
                            parts[5].charAt(0)
                    ));
                }
            });
            LoggerUtil.info("Fayl muvaffaqiyatli yuklandi: " + filePath);
        } catch (IOException e) {
            LoggerUtil.error("Faylni yuklashda xato: " + e.getMessage());
        }
        return questions;
    }
}
