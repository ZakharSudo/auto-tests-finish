import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class ArticleTest extends BaseTest {

    @Test
    public void javaArticleDisplaysTitleAndInfobox() {
        driver.get("https://en.wikipedia.org/wiki/Java_(programming_language)");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading"))
        );
        Assert.assertEquals(
                heading.getText(),
                "Java (programming language)",
                "Заголовок статьи должен совпадать с ожидаемым"
        );

        WebElement infobox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("infobox"))
        );
        Assert.assertTrue(infobox.isDisplayed(), "Инфобокс статьи должен быть виден");
    }
}