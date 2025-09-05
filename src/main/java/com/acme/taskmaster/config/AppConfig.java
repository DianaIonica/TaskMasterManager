package com.acme.taskmaster.config;

import java.io.IOException;
import java.nio.file.*;
import java.util.Properties;


public class AppConfig {
private final Properties p = new Properties();
public AppConfig() {
Path path = Paths.get("config", "application.properties");
if (Files.exists(path)) {
try (var in = Files.newInputStream(path)) { p.load(in); }
catch (IOException ignored) { }
}
}
public String get(String key, String def) { return p.getProperty(key, def); }
}