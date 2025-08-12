package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = {"src/test/resources/features"},      // Path to feature files
	    glue = {"Stepdefinitions"},              // Package for step definitions and hooks
	    tags="@smoke",
	    		plugin = {
	    		        "pretty",
	    		        "html:target/cucumber-html-report",
	    		        "json:target/cucumber.json",
	    		        "rerun:target/rerun.txt",
	    		       	  "runners.CucumberExtentReportPlugin" 		    
	    		        },
	    		
	    		 monochrome = false
	    
	   
	)
	public class TestRunner extends AbstractTestNGCucumberTests {
	    // Empty class - the annotations drive the configuration
}