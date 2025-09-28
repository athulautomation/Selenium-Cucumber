package stepDefinitions;

import java.net.MalformedURLException;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;

public class Hooks {

    @After
    public void tearDown() {
        DriverFactory.quitDriver(); // closes browser for every scenario
    }

    @Before
    public void setUp() throws MalformedURLException {
        // Runs before each scenario
        DriverFactory.getDriver();
        System.out.println("Browser launched before scenario");
    }
}
