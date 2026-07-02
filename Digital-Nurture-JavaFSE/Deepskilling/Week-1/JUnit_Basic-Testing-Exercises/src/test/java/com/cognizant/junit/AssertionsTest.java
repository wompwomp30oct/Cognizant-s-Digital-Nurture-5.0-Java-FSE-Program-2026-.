package com.cognizant.junit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class AssertionsTest {

    @Test
    public void testAssertions() {
        // Assert equals — checks two values are equal
        assertEquals(5, 2 + 3);

        // Assert true — checks a condition holds
        assertTrue(5 > 3);

        // Assert false — checks a condition does NOT hold
        assertFalse(5 < 3);

        // Assert null — checks a reference is null
        assertNull(null);

        // Assert not null — checks a reference is NOT null
        assertNotNull(new Object());
    }
}