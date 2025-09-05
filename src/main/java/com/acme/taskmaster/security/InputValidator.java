package com.acme.taskmaster.security;


public class InputValidator {
public static boolean isNumeric(String s) { return s != null && s.matches("\\d+"); }
}