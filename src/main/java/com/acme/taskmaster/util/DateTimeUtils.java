package com.acme.taskmaster.util;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public final class DateTimeUtils {
private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
public static String fmt(LocalDateTime t) { return t == null ? "" : t.format(F); }
}