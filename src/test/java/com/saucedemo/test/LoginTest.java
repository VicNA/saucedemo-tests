package com.saucedemo.test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.page.InventoryPage;
import com.saucedemo.page.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@Epic("Authorization")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test
    @Story("Пользователь может успешно войти в систему")
    void successfulLogin() {
        log.info("TEST START: успешный вход в систему");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assertions.assertTrue(inventoryPage.isOpened());

        log.info("TEST PASSED: успешный вход подтверждён");
    }

    @Test
    @Story("Система отображает ошибку при неверных учетных данных")
    void loginWithWrongPassword() {
        log.info("TEST START: логин с неверным паролем");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "wrong_password");

        Assertions.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));

        log.info("TEST PASSED: ошибка при неверном пароле отображена");
    }

    @Test
    @Story("Система блокирует вход заблокированным пользователям")
    void loginLockedUser() {
        log.info("TEST START: логин заблокированного пользователя");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        Assertions.assertTrue(loginPage.getErrorMessage().contains("locked out"));

        log.info("TEST PASSED: заблокированный пользователь не вошёл");
    }

    @Test
    @Story("Система требует заполнения обязательных полей")
    void loginWithEmptyFields() {
        log.info("TEST START: логин с пустыми полями");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");

        Assertions.assertTrue(loginPage.getErrorMessage().contains("Username is required"));

        log.info("TEST PASSED: ошибка для пустых полей отображена");
    }

    @Test
    @Story("Система корректно обрабатывает пользователей с задержками ответа")
    void loginPerformanceGlitchUser() {
        log.info("TEST START: логин performance_glitch_user");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("performance_glitch_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assertions.assertTrue(inventoryPage.isOpened());

        log.info("TEST PASSED: performance_glitch_user вошёл в систему");
    }
}
