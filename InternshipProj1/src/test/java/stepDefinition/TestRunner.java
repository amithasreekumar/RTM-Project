package stepDefinition;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions
(
	features="src/test/java/FeatureFiles/"	,
	glue= {"stepDefinition"},
	tags="@sanity",
	
	
	
	plugin= {"pretty","html:target/HTMLReports/index.html",
			
	"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"// this is a plugin used for sparks extend report
			}
		)


public class TestRunner {

}
