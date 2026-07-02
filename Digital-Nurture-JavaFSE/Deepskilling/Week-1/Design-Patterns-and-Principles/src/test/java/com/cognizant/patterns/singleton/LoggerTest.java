package com.cognizant.patterns.singleton;

import static org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Test;

class LoggerTest {

    @Test
    void testSingletonInstance() {
        Logger instance1 = Logger.getInstance();
        Logger instance2 = Logger.getInstance();

        // assertSame checks reference equality — proves it's the SAME object, not just equal
        assertSame(instance1, instance2, "Both references should point to the same Logger instance");
    }
}