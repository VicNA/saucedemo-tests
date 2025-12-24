package com.saucedemo.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InventoryPage {

    private static final Logger log = LoggerFactory.getLogger(InventoryPage.class);

    @FindBy(id = "inventory_container")
    private WebElement inventoryContainer;

    public InventoryPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public boolean isOpened() {
        boolean opened = inventoryContainer.isDisplayed();
        log.info("InventoryPage открыта: {}", opened);
        return opened;
    }
}
