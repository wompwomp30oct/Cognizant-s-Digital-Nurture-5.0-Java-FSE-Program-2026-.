package com.cognizant.patterns.singleton;

public class Logger {

    // Single, shared instance — created only once
    private static Logger instance;

    // Private constructor prevents instantiation from outside the class
    private Logger() {
        System.out.println("Logger instance created.");
    }

    // Public global access point (thread-safe via synchronized)
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}