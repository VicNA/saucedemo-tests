package com.saucedemo.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPage {

    public static final Logger log = LoggerFactory.getLogger(LoginPage.class);

    @FindBy(id = "user-name")
    private WebElement usernameInput;


    @FindBy(id = "password")
    private WebElement passwordInput;


    @FindBy(id = "login-button")
    private WebElement loginButton;


    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void login(String username, String password) {
        log.info("Попытка входа в систему. Пользователь: {}", username);

        usernameInput.clear();
        passwordInput.clear();

        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);

        loginButton.click();

        log.info("Нажата кнопка Login");
    }

    public String getErrorMessage() {
        String message = errorMessage.getText();
        log.warn("Отображено сообщение об ошибке: {}", message);

        return message;
    }
}
