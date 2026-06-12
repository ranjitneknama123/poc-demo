package org.example.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.example.context.BrowserManager;
import org.example.utils.ConfigUtil;
import org.example.utils.ReportingUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestHooks {

    private static final Logger logger =
            LoggerFactory.getLogger(TestHooks.class);

    @Before
    public void beforeScenario(Scenario scenario) {

        logger.info("=====================================");
        logger.info("Starting Scenario: {}", scenario.getName());
        logger.info("Thread ID: {}", Thread.currentThread().getId());
        logger.info("=====================================");

        try {

            ReportingUtil.step(
                    "Initializing browser for scenario: "
                            + scenario.getName());

            // Ensure Allure results directory exists
            String reportPath =
                    ConfigUtil.getProperty(
                            "report.path",
                            "target/allure-results");

            Path allurePath = Paths.get(reportPath);

            Files.createDirectories(allurePath);

            System.setProperty(
                    "allure.results.directory",
                    reportPath);

            // Initialize browser
            boolean headed = !ConfigUtil.isHeadless();

            BrowserManager.initializeBrowser(headed);

            logger.info(
                    "Browser initialized successfully for Thread {}",
                    Thread.currentThread().getId());

        } catch (Exception e) {

            logger.error(
                    "Failed to initialize browser for scenario: {}",
                    scenario.getName(),
                    e);

            throw new RuntimeException(
                    "Browser initialization failed",
                    e);
        }
    }

    @After
    public void afterScenario(Scenario scenario) {

        logger.info("=====================================");
        logger.info("Finishing Scenario: {}", scenario.getName());
        logger.info("Status: {}", scenario.getStatus());
        logger.info("Thread ID: {}", Thread.currentThread().getId());
        logger.info("=====================================");

        try {

            // Screenshot on failure
            if (scenario.isFailed()) {

                logger.error(
                        "Scenario failed: {}",
                        scenario.getName());

                if (ConfigUtil.isScreenshotOnFailure()) {

                    ReportingUtil.attachScreenshot(
                            BrowserManager.getPage(),
                            scenario.getName() + "_FAILED");

                    logger.info(
                            "Screenshot attached successfully");
                }
            }

        } catch (Exception e) {

            logger.error(
                    "Error while capturing screenshot",
                    e);

        } finally {

            try {

                BrowserManager.closeBrowser();

                logger.info(
                        "Browser closed successfully for Thread {}",
                        Thread.currentThread().getId());

            } catch (Exception e) {

                logger.error(
                        "Error while closing browser",
                        e);
            }
        }
    }
}