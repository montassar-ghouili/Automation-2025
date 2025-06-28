import static org.junit.Assert.assertEquals;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.example.practiceautomation.po.HomePage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HomeTest {
    private WebDriver driver;
    private String baseUrl;
    private JavascriptExecutor js;
    private HomePage homepage;
    

    @Before
    public void setUp() throws Exception {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        baseUrl = "https://www.expertest.tn/";

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        js = (JavascriptExecutor) driver;

        homepage = new HomePage(driver);

        System.out.println("End of setup");
    }

    @Test
    public void test() {
        driver.get(baseUrl);
        homepage.log.info("Ouverture de la page web");

        assertEquals("logo2-copy", homepage.getLogo().getAttribute("alt"));
        homepage.log.info("Logo est correctement affiché : OK");

        assertEquals(8, homepage.getMenu().size());
        homepage.log.info("Nombre des sous-menus est correct : OK");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(homepage.getBeginButton()));
        assertEquals("Begin !", homepage.getBeginButton().getText());
        homepage.log.info("Le texte 'Begin' est affiché : OK");
    }

    @After
    public void tearDown() throws Exception {
        if (driver != null) {
            driver.quit();
        }
    }
}
