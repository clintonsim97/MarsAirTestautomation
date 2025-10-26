package StepDefinitions;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",          // Path to feature files
    glue = {"StepDefinitions"},                        // Step definition package(s)
    plugin = {
        "pretty",
        "html:target/cucumber-report.html",            // HTML report
        "json:target/cucumber.json"                    // JSON report
    },
    monochrome = true,                                 // Cleaner console output
    dryRun = false                                  // Set to true only to check step bindings
            
)
public class Runner {
    // This class remains empty — its purpose is to run the Cucumber tests.
}
