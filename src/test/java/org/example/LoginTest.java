package org.example;

import io.qameta.allure.Feature;
import org.example.helpers.DriverFactory;
import org.example.helpers.User;
import org.example.helpers.UserActions;
import org.example.pages.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@Feature("Вход")
public class LoginTest {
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
    @DisplayName("вход по кнопке «Войти в аккаунт» на главной")
    public void testLoginFromMainPage() {
        userActions.signUpUser(user);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(user.getEmail(),  user.getPassword());
        loginPage.clickLoginButton();

        mainPage.checkIsLogged(wait);
    }

    @Test
    @DisplayName("вход через кнопку «Личный кабинет»")
    public void testLoginFromAccountPage() {
        userActions.signUpUser(user);

        Header header = new Header(driver);
        header.clickAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(user.getEmail(),  user.getPassword());
        loginPage.clickLoginButton();

        MainPage mainPage = new MainPage(driver);
        mainPage.checkIsLogged(wait);
    }

    @Test
    @DisplayName("вход через кнопку в форме регистрации")
    public void testLoginFromRegistrationPage() {
        userActions.signUpUser(user);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignUpLink();

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.clickLoginLink();

        loginPage.fillLoginForm(user.getEmail(),  user.getPassword());
        loginPage.clickLoginButton();

        mainPage.checkIsLogged(wait);
    }

    @Test
    @DisplayName("вход через кнопку в форме восстановления пароля")
    public void testLoginFromRestorePage() {
        userActions.signUpUser(user);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRestoreLink();

        RestorePage restorePage = new RestorePage(driver);
        restorePage.clickLoginLink();

        loginPage.fillLoginForm(user.getEmail(),  user.getPassword());
        loginPage.clickLoginButton();

        mainPage.checkIsLogged(wait);
    }

}
