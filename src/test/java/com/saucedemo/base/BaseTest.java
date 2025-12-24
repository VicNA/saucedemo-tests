package com.saucedemo.base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BaseTest {

    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        log.info("Запуск браузера");

        driver = DriverFactory.createDriver(System.getProperty("browser", "chrome"));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        log.info("Открыт сайт saucedemo.com");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            log.info("Закрытие браузера");
            driver.quit();
        }
    }
}
