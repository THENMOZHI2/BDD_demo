package runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	features="src\\test\\resources\\features\\placeorder.feature",
	glue="stepDefinitions",
	plugin= {"pretty","html:reports/Cucumber-html-report.html"}
	
)
public class Testrunner extends AbstractTestNGCucumberTests {

}