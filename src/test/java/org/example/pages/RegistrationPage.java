package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationPage {
    private WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    //поле Имя
    private By nameField = By.xpath(".//label[text()='Имя']/following-sibling::input");
    //поле Email
    private By emailField = By.xpath(".//label[text()='Email']/following-sibling::input");
    //поле Пароль
    private By passwordField = By.xpath(".//input[@name='Пароль']");
    //кнопка Зарегистрироваться
    private By signUpButton = By.xpath(".//button[text()='Зарегистрироваться']");
    //кнопка Войти
    private By loginLink = By.xpath(".//a[text()='Войти']");
    //ошибка Некорректный пароль
    private By passwordError = By.xpath(".//p[text()='Некорректный пароль']");

    @Step("Заполнить поле Имя")
    public void inputName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Заполнить поле Емэйл")
    public void inputEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Заполнить поле Пароль")
    public void inputPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Нажать кнопку Зарегистрироваться")
    public void clickSignUpButton() {
        driver.findElement(signUpButton).click();
    }

    @Step("Нажать кнопку Войти")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Заполнить форму регистрации")
    public void fillRegistrationForm(String name, String email, String password) {
        inputName(name);
        inputEmail(email);
        inputPassword(password);
    }

    @Step("Проверить отображение ошибки пароля на форме регистрации")
    public void checkRegistrationError(WebDriverWait wait) {
        WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordError)
        );
        assertTrue(error.isDisplayed());
    }
}
