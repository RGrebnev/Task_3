package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Header {
    private WebDriver driver;

    public Header(WebDriver driver) {
        this.driver = driver;
    }

    //кнопка "Личный кабинет"
    private By accountButton = By.xpath(".//p[text()='Личный Кабинет']");
    //лого
    private By logo = By.xpath(".//div[starts-with(@class, 'AppHeader_header__logo')]/a");
    //кнопка Конструктор
    private By constructorButton = By.xpath(".//p[text()='Конструктор']/..");

    @Step("Нажать кнопку Личный кабинет")
    public void clickAccountButton() {
        driver.findElement(accountButton).click();
    }

    @Step("Нажать на логотип")
    public void clickLogo() {
        driver.findElement(logo).click();
    }

    @Step("Нажать на кнопку Конструктор")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

}
