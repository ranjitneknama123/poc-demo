package org.example;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"org.example.stepdefinitions", "org.example.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/smoke.html",
                "json:target/cucumber-reports/smoke.json"
        },
        tags = "@Regression"
)
public class RegressionTestRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
