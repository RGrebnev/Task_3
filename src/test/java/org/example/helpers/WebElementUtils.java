package org.example.helpers;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebElementUtils {
    private WebElementUtils() {
    }

    public static boolean isClickable(WebDriver driver, WebElement element) {
        try {
            Boolean b = (Boolean) ((JavascriptExecutor) driver).executeScript(
                    "var rect = arguments[0].getBoundingClientRect();" +
                            "var elementFromPoint = document.elementFromPoint(rect.x + rect.width/2, rect.y + rect.height/2);" +
                            "return elementFromPoint === arguments[0] || arguments[0].contains(elementFromPoint);",
                    element
            );
            return b;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isElementInViewport(WebDriver driver, WebElement element) {
        Boolean b = (Boolean) ((JavascriptExecutor) driver).executeScript(
                "const rect = arguments[0].getBoundingClientRect(); " +
                        "return (rect.top >= 0 && rect.bottom <= window.innerHeight);",
                element
        );
        return b;
    }
}
