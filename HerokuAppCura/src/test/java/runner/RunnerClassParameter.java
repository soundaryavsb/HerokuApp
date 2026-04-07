package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src\\test\\resources\\Features",
		glue = "stepDefinition",
		tags = "@Smoke"
		)
public class RunnerClassParameter extends AbstractTestNGCucumberTests{

}
