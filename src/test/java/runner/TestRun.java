package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
                 //features ={".//features/loginfeature.feature"},
                 features =  {".//features/loginfeature.feature",".//features/customers_creation.feature"}, // for specific feature file 
                 // for all then use this {".//features/"}
                 glue = "stepdefinition", 
                 dryRun = false, 
                 monochrome = true, 
                 tags = "@sanity", //"@sanity or @regression" // "@sanity and @regression" //"@sanity and not @regression"
                 plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}) // this for extent report 
                 //plugin = { "pretty","html:target/cucumber_reports/Cucumber_sanity_both_feature.html"}) //- this for html report
                //plugin = { "pretty","json:target/cucumber_reports/cucumber1.json"}) // this for json report
                //plugin = { "pretty","junit:target/cucumber_reports/cucumber2.xml"}) // this for xml report //loginfeature

public class TestRun
{
	// this class should be empty

}
