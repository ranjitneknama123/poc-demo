package org.example.utils;

import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Assertion utility class for common test validations
 */
public class AssertionUtil {
    private static final Logger logger = LoggerFactory.getLogger(AssertionUtil.class);

    /**
     * Assert text equals
     */
    public static void assertTextEquals(String actual, String expected, String message) {
        logger.info("Asserting text equals - Expected: " + expected + ", Actual: " + actual);
        Assert.assertEquals(actual, expected, message);
    }

    /**
     * Assert text contains
     */
    public static void assertTextContains(String actual, String expected, String message) {
        logger.info("Asserting text contains - Expected substring: " + expected);
        Assert.assertTrue(actual != null && actual.contains(expected), message);
    }

    /**
     * Assert condition is true
     */
    public static void assertTrue(boolean condition, String message) {
        logger.info("Asserting condition is true - Message: " + message);
        Assert.assertTrue(condition, message);
    }

    /**
     * Assert condition is false
     */
    public static void assertFalse(boolean condition, String message) {
        logger.info("Asserting condition is false - Message: " + message);
        Assert.assertFalse(condition, message);
    }

    /**
     * Assert object is not null
     */
    public static void assertNotNull(Object object, String message) {
        logger.info("Asserting object is not null - Message: " + message);
        Assert.assertNotNull(object, message);
    }

    /**
     * Assert object is null
     */
    public static void assertNull(Object object, String message) {
        logger.info("Asserting object is null - Message: " + message);
        Assert.assertNull(object, message);
    }

    /**
     * Assert equals with objects
     */
    public static void assertEquals(Object actual, Object expected, String message) {
        logger.info("Asserting equals - Expected: " + expected + ", Actual: " + actual);
        Assert.assertEquals(actual, expected, message);
    }

    /**
     * Assert not equals with objects
     */
    public static void assertNotEquals(Object actual, Object expected, String message) {
        logger.info("Asserting not equals - Expected: " + expected + ", Actual: " + actual);
        Assert.assertNotEquals(actual, expected, message);
    }

    /**
     * Fail test with message
     */
    public static void fail(String message) {
        logger.error("Test failed: " + message);
        Assert.fail(message);
    }
}

