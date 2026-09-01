package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

import static org.example.helpers.WebElementUtils.isClickable;
import static org.example.helpers.WebElementUtils.isElementInViewport;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPage {
    private WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }
    //кнопка "Войти в аккаунт"
    private By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    //кнопка "Оформить заказ"
    private By orderButton = By.xpath(".//button[text()='Оформить заказ']");
    //секция Соберите бургеры
    private By ingredientsSection = By.xpath(".//section[starts-with(@class, 'BurgerIngredients_ingredients')]");
    //кнопка выбора ингридиентов
    private By ingredientButton = By.xpath(".//span[text()]/..");
    //разделы ингредиентов
    private By getIngredientSection(String ingredientName) {
        return By.xpath(String.format(".//h2[text()='%s']", ingredientName));
    }
    //кнопка ингридиента
    private By getIngredientButton(String ingredientName) {
        return By.xpath(String.format(".//span[text()='%s']/..", ingredientName));
    }

    @Step("Нажать кнопку Войти в аккаунт")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Проверить загрузку главной страницы без авторизации")
    public void checkMainPage_notLogged(WebDriverWait wait) {
        WebElement login = wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginButton)
        );
        assertAll(
                () -> assertTrue(login.isDisplayed()),
                () -> assertTrue(login.isEnabled())
        );
    }

    @Step("Проверить загрузку страницы с авторизацией")
    public void checkIsLogged(WebDriverWait wait) {
        WebElement orderButtonElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(orderButton)
        );
        assertAll(
                () -> assertTrue(orderButtonElement.isDisplayed()),
                () -> assertTrue(orderButtonElement.isEnabled())
        );
    }

    @Step("Проверить наличие блока ингредиентов")
    public void checkIngredientsSectionIsPresent(WebDriverWait wait) {
        WebElement ingredientsSectionElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ingredientsSection)
        );
        assertTrue(ingredientsSectionElement.isDisplayed());
    }

    @Step("Проверить переход на нужную вкладку")
    public void checkIngredientSectionIsPresent(WebDriverWait wait, String ingredientName) {
        WebElement ingredientSectionElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(getIngredientSection(ingredientName))
        );
        WebElement ingredientButtonElement = driver.findElement(getIngredientButton(ingredientName));
        assertTrue(isElementInViewport(driver, ingredientSectionElement));
        assertTrue(ingredientButtonElement.getAttribute("class").contains("tab_type_current"));
    }

    @Step("Нажать кнопку типа ингредиента в конструкторе")
    public void clickIngredientButton(String ingredientName) {
        List<WebElement> ingrs = driver.findElement(ingredientsSection).findElements(ingredientButton);
        WebElement lastIngr = ingrs.get(ingrs.size() - 1);
        lastIngr.click();
        if (!lastIngr.getText().equals(ingredientName)) {
            for (WebElement ingr : ingrs) {
                if (ingr.getText().equals(ingredientName)) {
                    ingr.click();
                    break;
                }
            }
        }
    }
}
