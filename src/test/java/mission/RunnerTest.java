package mission;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/UI-Test.feature",
        glue = {"mission"},
        plugin = {
                "pretty",
                "html:test-output/cucumber-reports/report.html",
                "json:test-output/cucumber-reports/report.json",
                "rerun:test-output/cucumber-reports/rerun.txt"
        },
        monochrome = true
)
public class RunnerTest extends AbstractTestNGCucumberTests {
}