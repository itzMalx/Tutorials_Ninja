package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import Utils.Base;

public class hooks extends Base {

    @Before
    public void setUp() {

        setup();
    }

    @After
    public void tearDown() {
        closeBrowser();
    }
}