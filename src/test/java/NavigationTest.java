import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class NavigationTest extends BaseTest {

    @Test
    public void clickingContentsOpensContentsPage() {
        driver.get("https://en.wikipedia.org/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Раскрываем меню
        WebElement menuToggle = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("vector-main-menu-dropdown"))
        );
        menuToggle.click();

        // Кликаем по ссылке Contents
        WebElement contentsLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("n-contents"))
        );
        contentsLink.click();

        wait.until(ExpectedConditions.urlContains("Wikipedia:Contents"));

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading"))
        );
        Assert.assertTrue(
                heading.getText().toLowerCase().contains("contents"),
                "Заголовок должен содержать 'Contents', но был: " + heading.getText()
        );
    }

    @Test
    public void clickingCurrentEventsOpensPortalPage() {
        driver.get("https://en.wikipedia.org/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement menuToggle = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("vector-main-menu-dropdown"))
        );
        menuToggle.click();

        WebElement link = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("n-currentevents"))
        );
        link.click();

        wait.until(ExpectedConditions.urlContains("Portal:Current_events"));

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading"))
        );
        Assert.assertTrue(
                heading.getText().toLowerCase().contains("current events"),
                "Заголовок должен содержать 'Current events', но был: " + heading.getText()
        );
    }
}