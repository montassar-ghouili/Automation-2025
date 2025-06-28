import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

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

import com.example.practiceautomation.po.MembershipPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MembershipTest {

    private WebDriver driver;
    private String baseUrl;
    private JavascriptExecutor js;
    private MembershipPage membershippage;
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

        membershippage = new MembershipPage(driver);

        System.out.println("End of setup"); 
    }


	@Test
	public void test() {
		
        driver.get(baseUrl);
        membershippage.log.info("Ouverture de la page web");
        membershippage.getIdentifiant().sendKeys(email);
        membershippage.log.info("email est bien inseré : OK");
        membershippage.getPassword().sendKeys(password);
        membershippage.log.info("password est bien inseré : OK");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        membershippage.getSubmit().click();
        membershippage.log.info("Accces avec succes a mon compte page : OK");
        wait.until(ExpectedConditions.visibilityOf(membershippage.getDeconnexion()));
        assertEquals("Déconnexion", membershippage.getDeconnexion().getText());
        membershippage.log.info("Le texte 'Déconnexion' est affiché : OK");
        wait.until(ExpectedConditions.visibilityOf(membershippage.getMemberships()));
        assertEquals("Memberships", membershippage.getMemberships().getText());
        membershippage.log.info("Le texte 'Memberships' est affiché : OK");
        membershippage.getMemberships().click();
        membershippage.log.info("Accès correctement à la page Memberships : OK");

        wait.until(ExpectedConditions.visibilityOf(membershippage.getISTQBPack()));
        String expectedText = "Pack Révision Client - ISTQB Foundation 4.0";
        String actualText = membershippage.getISTQBPack().getText();
        assertTrue("Le texte affiché est incorrect : " + actualText, actualText.contains(expectedText));
        membershippage.log.info("Pack Révision Client - ISTQB Foundation 4.0 est disponible affiché  : OK");
        
        wait.until(ExpectedConditions.visibilityOf(membershippage.getA4QPack()));
        String expectedText1 = "Pack Révision Client - Selenium A4Q - Foundation";
        String actualText1 = membershippage.getA4QPack().getText();
        assertTrue("Le texte affiché est incorrect : " + actualText1, actualText1.contains(expectedText1));
        membershippage.log.info("Pack Révision Client - Selenium A4Q - Foundation est disponible affiché  : OK");

        membershippage.getDashboard().click();
        membershippage.getDeconnexion().click();
        membershippage.log.info("Goodbye see you in the next test : OK");
		
		

 
	}
	
	
	@After
    public void tearDown() throws Exception {
        if (driver != null) {
            driver.quit();
        }
    }

}
