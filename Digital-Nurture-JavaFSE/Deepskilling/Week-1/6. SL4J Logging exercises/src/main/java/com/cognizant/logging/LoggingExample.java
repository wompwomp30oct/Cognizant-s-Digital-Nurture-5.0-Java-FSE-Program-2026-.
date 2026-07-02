package com.cognizant.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingExample {

    // Logger is tied to this specific class — its name appears in every log line,
    // which makes it easy to trace which class produced a given log message
    private static final Logger logger = LoggerFactory.getLogger(LoggingExample.class);

    public static void main(String[] args) {
        logger.error("This is an error message");
        logger.warn("This is a warning message");

        // A couple extra levels for completeness/demonstration —
        // these won't print by default since Logback's default root level is DEBUG,
        // but INFO will show; TRACE typically won't unless explicitly configured
        logger.info("This is an info message");
        logger.debug("This is a debug message");
    }
}