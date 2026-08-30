package org.example;

import io.qameta.allure.Feature;
import org.example.helpers.DriverFactory;
import org.example.helpers.User;
import org.example.helpers.UserActions;
import org.example.pages.LoginPage;
import org.example.pages.MainPage;
import org.example.pages.RegistrationPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Random;

@Feature("Регистрация")
public class RegistrationTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private UserActions userActions = new UserActions();
    User user;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        user = userActions.createUser();
        driver.get("https://qa-stellarburgers.education-services.ru");
        MainPage mainPage = new MainPage(driver);
        mainPage.checkMainPage_notLogged(wait);
    }

    @AfterEach
    public void tearDown() {
        DriverFactory.quitDriver();
        userActions.deleteUser(user);
    }

    @Test
    @DisplayName("Успешная регистрация")
    public void testRegistration() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignUpLink();

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.fillRegistrationForm(user.getName(),  user.getEmail(), user.getPassword());
        registrationPage.clickSignUpButton();

        loginPage.checkLoginForm(wait);
    }

    @Test
    @DisplayName("Ошибка регистрации из-за некорректного пароля")
    public void testRegistrationError() {
        user.setPassword(String.valueOf(new Random().nextInt(1000)));

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignUpLink();

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.fillRegistrationForm(user.getName(),  user.getEmail(), user.getPassword());
        registrationPage.clickSignUpButton();

        registrationPage.checkRegistrationError(wait);
    }


}
