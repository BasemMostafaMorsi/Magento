package com.magento.tests;

import com.magento.drivers.GUIDriver;
import com.magento.drivers.WebDriverProvider;
import com.magento.utils.dataReader.JsonReader;
import org.openqa.selenium.WebDriver;

public class BaseTest implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;





    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}
