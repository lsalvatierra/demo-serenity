package pe.edu.cibertec.demoserenity;


import io.cucumber.core.options.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/*
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        plugin = {"pretty"},
        features = "src/test/resources/features",
        glue = "com.cibertec.automation.definitions",
        tags = "@RegresionSimple"
)
@ConfigurationParameter(key = Constants.FILTER_TAGS_PROPERTY_NAME, value = "@RegresionSimple")

*/
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = Constants.GLUE_PROPERTY_NAME, value = "pe.edu.cibertec.demoserenity.definitions")
//@ConfigurationParameter(key = Constants.PLUGIN_PROPERTY_NAME, value = "net.serenitybdd.cucumber.actor.SerenitySubscriptions")
@ConfigurationParameter(key = Constants.FILTER_TAGS_PROPERTY_NAME, value = "@RegresionSimple")
public class RunnerTest {
}
