package runnerTest;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

import org.junit.runner.RunWith;



@RunWith(Cucumber.class)
@CucumberOptions(
		features = "C://Users//Vipul Parmar//eclipse-workspace//nopCommereceV001_Cucumber1//Features//orangeHrm.feature",
		glue = "stepDefination"
		)
public class TestRunner {

}
