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

import com.example.practiceautomation.po.MoncomptePage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MoncompteTest {
    private WebDriver driver;
    private String baseUrl;
    private JavascriptExecutor js;
    private MoncomptePage moncomptepage;
    private String email, password;

	@Before
    public void setUp() throws Exception {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        baseUrl = "https://www.expertest.tn/mon-compte/";
        this.email = "ghouilimontassar@gmail.com";
        this.password = "24260145@Monta";

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        js = (JavascriptExecutor) driver;

        moncomptepage = new MoncomptePage(driver);

        System.out.println("End of setup"); 
    }


	@Test
	public void test() {
        driver.get(baseUrl);
        moncomptepage.log.info("Ouverture de la page web");
        moncomptepage.getIdentifiant().sendKeys(email);
        moncomptepage.log.info("email est bien inseré : OK");
        moncomptepage.getPassword().sendKeys(password);
        moncomptepage.log.info("password est bien inseré : OK");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        moncomptepage.getSubmit().click();
        moncomptepage.log.info("Accces avec succes a mon compte page : OK");
        wait.until(ExpectedConditions.visibilityOf(moncomptepage.getDeconnexion()));
        assertEquals("Déconnexion", moncomptepage.getDeconnexion().getText());
        moncomptepage.log.info("Le texte 'Déconnexion' est affiché : OK");
        wait.until(ExpectedConditions.visibilityOf(moncomptepage.getMemberships()));
        assertEquals("Memberships", moncomptepage.getMemberships().getText());
        moncomptepage.log.info("Le texte 'Memberships' est affiché : OK");
	}
		

	
	@After
    public void tearDown() throws Exception {
        if (driver != null) {
            driver.quit();
        }
    }

}
