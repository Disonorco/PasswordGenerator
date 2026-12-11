package com.example;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * Генератор паролей по заданным параметрам
 */
public class PassGen {
    private static final String rull = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String rulu = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
    private static final String enll = "abcdefghijklmnopqrstuvwxyz";
    private static final String enlu = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String digs = "0123456789";
    private static final String spcs = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    private final SecureRandom rnd = new SecureRandom();
    private static final Logger log = LogManager.getLogger(PassGen.class);

    /**
     * Генерирует пароль по заданным параметрам
     * Сначала добавляет обязательные цифры, затем заполняет строку
     * случайными символами из доступного набора и перемешивает результат
     * @param s параметры генерации
     * @return сгенерированный пароль
     */
    public String gen(PassSettings s) {
        long start = System.currentTimeMillis();
        String params = s.toLogString();
        try {
            chk(s);
            List<Character> chars = new ArrayList<>();
            StringBuilder pool = new StringBuilder();
            if (s.isreqdig() && s.getreqdigstr() != null && !s.getreqdigstr().isEmpty()) {
                for (char c : s.getreqdigstr().toCharArray()) {
                    if (!Character.isDigit(c)) {
                        throw new IllegalArgumentException("В поле обязательных должны быть только цифры");
                    }
                }
                if (s.getreqdigstr().length() > s.getlen()) {
                    throw new IllegalArgumentException("Обязательных цифр больше длины");
                }
                for (char c : s.getreqdigstr().toCharArray()) {
                    chars.add(c);
                }
            }
            if (s.isdig()) pool.append(digs);
            if (s.isspec()) pool.append(spcs);
            if (s.isru()) {
                if (s.islow()) pool.append(rull);
                if (s.isup()) pool.append(rulu);
            }
            if (s.iseng()) {
                if (s.islow()) pool.append(enll);
                if (s.isup()) pool.append(enlu);
            }
            int rem = s.getlen() - chars.size();
            for (int i = 0; i < rem; i++) {
                int idx = rnd.nextInt(pool.length());
                chars.add(pool.charAt(idx));
            }
            Collections.shuffle(chars, rnd);
            StringBuilder res = new StringBuilder();
            for (char c : chars) {
                res.append(c);
            }
            long duration = System.currentTimeMillis() - start;
            log.info("Пароль сгенерирован за {} мс [{}]", duration, params);
            return res.toString();

        } catch (Exception e) {
            long duration = System.currentTimeMillis() - start;
            log.error("Ошибка генерации: {}", e.getMessage());
            throw e;
        }
    }

    /**
     * Проверяет корректность параметров перед генерацией
     * @param s параметры генерации
     */
    private void chk(PassSettings s) {
        if (s.getlen() < 1) {
            throw new IllegalArgumentException("Длина пароля должна быть > 0");
        }
        if (!s.isru() && !s.iseng() && !s.isdig() && !s.isspec()) {
            throw new IllegalArgumentException("Выберите хотя бы 1 набор символов");
        }
        if ((s.isru() || s.iseng()) && !s.isup() && !s.islow()) {
            throw new IllegalArgumentException("Выберите хотя бы 1 регистр");
        }
    }
}