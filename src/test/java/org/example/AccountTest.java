package org.example;

import io.qameta.allure.Feature;
import org.example.helpers.DriverFactory;
import org.example.helpers.User;
import org.example.helpers.UserActions;
import org.example.pages.AccountPage;
import org.example.pages.Header;
import org.example.pages.LoginPage;
import org.example.pages.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@Feature("Личный кабинет")
public class AccountTest {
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
    @DisplayName("Переход в личный кабинет")
    public void testOpenAccountPage() {
        userActions.signUpUser(user);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(user.getEmail(),  user.getPassword());
        loginPage.clickLoginButton();

        Header header = new Header(driver);
        header.clickAccountButton();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.checkAccountPage(wait);
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на «Конструктор»")
    public void testOpenConstructorFromConstructorButton() {
        userActions.signUpUser(user);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(user.getEmail(),  user.getPassword());
        loginPage.clickLoginButton();

        Header header = new Header(driver);
        header.clickAccountButton();
        header.clickConstructorButton();

        mainPage.checkIngredientsSectionIsPresent(wait);
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    public void testOpenConstructorFromLogo() {
        userActions.signUpUser(user);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(user.getEmail(),  user.getPassword());
        loginPage.clickLoginButton();

        Header header = new Header(driver);
        header.clickAccountButton();
        header.clickLogo();

        mainPage.checkIngredientsSectionIsPresent(wait);
    }

    @Test
    @DisplayName("Выход из аккаунта")
    public void testLogout() {
        userActions.signUpUser(user);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(user.getEmail(),  user.getPassword());
        loginPage.clickLoginButton();

        Header header = new Header(driver);
        header.clickAccountButton();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickExitButton();

        loginPage.checkLoginForm(wait);
    }
}
