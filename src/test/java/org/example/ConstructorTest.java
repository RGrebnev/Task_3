package org.example;

import io.qameta.allure.Feature;
import org.example.helpers.DriverFactory;
import org.example.pages.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@Feature("Раздел Конструктор")
public class ConstructorTest {
        private WebDriver driver;
        private WebDriverWait wait;

        @BeforeEach
        public void setUp() {
            driver = DriverFactory.getDriver();
            wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            driver.get("https://qa-stellarburgers.education-services.ru");
            MainPage mainPage = new MainPage(driver);
            mainPage.checkMainPage_notLogged(wait);
        }

        @AfterEach
        public void tearDown() {
            DriverFactory.quitDriver();
        }

    @ParameterizedTest
    @DisplayName("переходы к разделам конструктора")
    @ValueSource(strings = {"Соусы", "Начинки", "Булки"})
    public void testOpenIngredientSection(String ingredientName) {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickIngredientButton(ingredientName);

        mainPage.checkIngredientSectionIsPresent(wait, ingredientName);
    }
}
