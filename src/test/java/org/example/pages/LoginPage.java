package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //поле Email
    private By emailField = By.xpath(".//label[text()='Email']/following-sibling::input");
    //поле Пароль
    private By passwordField = By.xpath(".//input[@name='Пароль']");
    //кнопка Войти
    private By loginButton = By.xpath(".//button[text()='Войти']");
    //кнопка Зарегистрироваться
    private By signUpLink = By.xpath(".//a[text()='Зарегистрироваться']");
    //кнопка Восстановить пароль
    private By restoreLink = By.xpath(".//a[text()='Восстановить пароль']");

    @Step("Заполнить поле Емэйл")
    public void inputEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Заполнить поле Пароль")
    public void inputPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Нажать кнопку Войти")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Нажать кнопку Зарегистрироваться")
    public void clickSignUpLink() {
        driver.findElement(signUpLink).click();
    }

    @Step("Нажать кнопку Восстановить пароль")
    public void clickRestoreLink() {
        driver.findElement(restoreLink).click();
    }

    @Step("Заполнить форму входа")
    public void fillLoginForm(String email, String password) {
        inputEmail(email);
        inputPassword(password);
    }

    @Step("Проверить наличие формы входа")
    public void checkLoginForm(WebDriverWait wait) {
        WebElement loginButtonElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginButton)
        );
        assertAll(
                () -> assertTrue(loginButtonElement.isDisplayed()),
                () -> assertTrue(loginButtonElement.isEnabled())
        );
    }
}