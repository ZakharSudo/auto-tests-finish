import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class HomepageTest extends BaseTest {

    @Test
    public void homepageDisplaysCoreElements() {
        driver.get("https://en.wikipedia.org/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement logo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("mw-logo"))
        );
        Assert.assertTrue(logo.isDisplayed(), "Логотип должен быть виден");

        WebElement search = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("searchInput"))
        );
        Assert.assertTrue(search.isDisplayed(), "Поле поиска должно быть видно");

        // Раскрываем главное меню, чтобы ссылки стали видимыми
        WebElement menuToggle = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("vector-main-menu-dropdown"))
        );
        menuToggle.click();

        WebElement contents = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("n-contents"))
        );
        Assert.assertTrue(contents.isDisplayed(), "Ссылка 'Contents' должна быть видна");
    }
}