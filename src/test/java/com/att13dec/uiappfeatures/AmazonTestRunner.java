package com.att13dec.uiappfeatures;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\resources\\appfeatures\\ScenarioOutline.feature"}
//		glue = {"com.att13dec.uiappfeatures"},
//		plugin = {"pretty", "html:target/cucumberreport/report.html"},
//		publish = true,
//		tags = "@sanity"
		
		
		
		
		)

public class AmazonTestRunner extends AbstractTestNGCucumberTests{

}
