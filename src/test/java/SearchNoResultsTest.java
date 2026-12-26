import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class SearchNoResultsTest extends BaseTest {

    @Test
    public void searchForGibberishShowsNoResultsMessage() {
        driver.get("https://en.wikipedia.org/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("searchInput"))
        );
        searchInput.sendKeys("qwertyuiopasdfghjklzxcvbnm1234567890xyz");
        searchInput.submit();

        WebElement noResults = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("mw-search-nonefound"))
        );
        Assert.assertTrue(
                noResults.getText().toLowerCase().contains("no results"),
                "Должно отображаться сообщение об отсутствии результатов, но было: " + noResults.getText()
        );
    }
}