import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class SearchTest extends BaseTest {

    @Test
    public void searchForJavaReturnsRelevantArticle() {
        driver.get("https://en.wikipedia.org/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("searchInput"))
        );

        searchInput.sendKeys("Java (programming language)");
        searchInput.submit();

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading"))
        );

        Assert.assertTrue(
                heading.getText().toLowerCase().contains("java"),
                "Заголовок статьи должен содержать 'Java'"
        );
    }
}