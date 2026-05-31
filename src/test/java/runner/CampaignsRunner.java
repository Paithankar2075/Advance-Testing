package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\resources\\appfeatures"},
		
		glue = {"steps", "hooks"},
		
		plugin = {"pretty"},
		
//		tags = "@campaigns",
		
		dryRun = false,
		
		publish = true
		
		
		
		)



public class CampaignsRunner extends AbstractTestNGCucumberTests {

}
