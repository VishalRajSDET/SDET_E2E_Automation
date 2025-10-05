package com.tests.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.tests.stepdefinitions", "com.tests.hooks"},
        plugin = {"pretty", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "html:target/cucumber-html-report",
                "json:target/cucumber.json"},
        monochrome = true
)
public class RunCucumberTest extends AbstractTestNGCucumberTests {

    /**
     * This allows scenarios (not whole feature files) to run in parallel.
     * @return
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios(){
        return super.scenarios();
    }

    /**
     * Summary
     *
     * Override → you are customizing the behavior from the parent class.
     * @DataProvider(parallel = true) → tells TestNG to run each scenario in its own thread.
     * return super.scenarios() → keeps the original mechanism of Cucumber providing scenarios, just now in parallel.
     *
     * 💡 Think of it like this:
     * You have 100 scenarios in your features.
     * Normally: 1 → 2 → 3 → ... → 100 (sequential).
     * With this setup: 1, 2, 3, … up to N run simultaneously in separate threads.
     */

    /**
     * Important: Without TestNG XML, the maximum number of threads will default to number of CPU cores,
     * not 12–20. You cannot directly force 20 threads purely in the runner class.
     */
}

/**
 * Summary
 * ========
 * The RunCucumberTest class is the single entry point for executing your entire BDD test suite.
 * You would typically run your tests by executing this class through the TestNG XML file or directly via Maven's Surefire plugin (using the mvn test command).
 * <p>
 * It tells the system: "Start a TestNG suite, find my features in the resources folder,
 * look for the matching code in the step definitions and hooks packages, and give me a nice HTML report at the end."
 */
