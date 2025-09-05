package com.acme.taskmaster;

import com.acme.taskmaster.cli.Cli;


public class App {
public static void main(String[] args) {
new Cli(null, null).run();
    }
public void run() {
        // Implementation of the run method
        System.out.println("Running CLI...");
    }
}