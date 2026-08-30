package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RestorePage {
    private WebDriver driver;

    public RestorePage(WebDriver driver) {
        this.driver = driver;
    }

    //кнопка Войти
    private By loginLink = By.xpath(".//a[text()='Войти']");

    @Step("Нажать кнопку Войти")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }
}
