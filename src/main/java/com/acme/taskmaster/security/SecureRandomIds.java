package com.acme.taskmaster.security;


import java.security.SecureRandom;


public final class SecureRandomIds {
private static final SecureRandom RNG = new SecureRandom();
private static final String ALPHA = "abcdefghijkmnopqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ23456789";
public static String newId() {
StringBuilder sb = new StringBuilder(10);
for (int i=0;i<10;i++) sb.append(ALPHA.charAt(RNG.nextInt(ALPHA.length())));
return sb.toString();
}
}