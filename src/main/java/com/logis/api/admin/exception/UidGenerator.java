package com.logis.api.admin.exception;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

public class UidGenerator {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    public static String generate() {

        String timestamp = LocalDateTime.now().format(FORMAT); // incluye mmm

        int random = ThreadLocalRandom.current().nextInt(0, 1000); // 000–999

        return "UID" + timestamp + String.format("%03d", random);
    }
}
