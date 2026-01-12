package com.hepsiburada.base;

import com.hepsiburada.driver.DriverManager;
import com.hepsiburada.listener.Listener;
import org.testng.annotations.*;
import java.net.MalformedURLException;

@Listeners(Listener.class)
public class BaseTest extends DriverManager {

    @Parameters("browser")
    @BeforeMethod(groups = {"hook"})
    public void before(@Optional("browser") String browser) throws MalformedURLException {
        setDriver(browser);
    }

    @AfterMethod(groups = {"hook"})
    public void after() {
        if (driver != null) {
            driver.quit();
        }
    }
}