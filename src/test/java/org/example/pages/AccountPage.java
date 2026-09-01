package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountPage {
    private WebDriver driver;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    //кнопка Выход
    private By exitButton = By.xpath(".//button[text()='Выход']");

    @Step("Нажать кнопку Выход")
    public void clickExitButton() {
        driver.findElement(exitButton).click();
    }

    @Step("Проверить отображение личного кабинета")
    public void checkAccountPage(WebDriverWait wait) {
        WebElement exitButtonElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(exitButton)
        );
        assertAll(
                () -> assertTrue(exitButtonElement.isDisplayed()),
                () -> assertTrue(exitButtonElement.isEnabled())
        );
    }
}
