package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseTest {

    @Before
    public void browserSetup() {
        setUp("https://automationexercise.com");
    }

    @After
    public void browserTearDown() {
        tearDown();
    }
}
