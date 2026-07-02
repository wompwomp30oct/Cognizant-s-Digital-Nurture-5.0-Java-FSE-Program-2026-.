package com.cognizant.junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AaaPatternTest {

    private Calculator calculator;

    // Runs BEFORE every single @Test method — sets up a fresh fixture each time
    @Before
    public void setUp() {
        calculator = new Calculator();
        System.out.println("Setup: new Calculator instance created.");
    }

    // Runs AFTER every single @Test method — cleans up, even if the test failed
    @After
    public void tearDown() {
        calculator = null;
        System.out.println("Teardown: Calculator instance cleared.");
    }

    @Test
    public void testAddition_followsAaaPattern() {
        // Arrange — set up inputs and expected result
        int a = 10;
        int b = 20;
        int expected = 30;

        // Act — perform the operation being tested
        int actual = calculator.add(a, b);

        // Assert — verify the outcome matches expectation
        assertEquals(expected, actual);
    }

    @Test
    public void testDivision_followsAaaPattern() {
        // Arrange
        int a = 10;
        int b = 2;
        int expected = 5;

        // Act
        int actual = calculator.divide(a, b);

        // Assert
        assertEquals(expected, actual);
    }
}