package Cucumber;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(features="src/test/java/Cucumber",glue="StepDefinitions",monochrome=true,tags="@Regression",plugin= {"html:target/cucmber.html"})
public class TestNgTestRunner extends AbstractTestNGCucumberTests {
	
	

}
