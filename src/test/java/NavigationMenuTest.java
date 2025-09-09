import java.net.MalformedURLException;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.logwire.pages.AccueilPage;
import com.logwire.tools.DriverTool;

@Tag("navigation-menu")
public class NavigationMenuTest {

    AccueilPage accueilPage;
    WebDriver driver;
    String baseUrl = "https://www.maif.fr";
    String expectedUrl;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        DriverTool.setupDriver();
        DriverTool.getDriver().get(baseUrl);
        System.out.println("Navigated to " + baseUrl);
        accueilPage = new AccueilPage(DriverTool.getDriver());
        WebElement cookieButton = DriverTool.getDriver().findElement(By.id("popin_tc_privacy_button_3"));
        cookieButton.click();

    }

    @AfterEach
    public void tearDown() {
        System.out.println("Test completed");
        DriverTool.closeDriver();
    }

    @Tag("tc-001")
    @Test
    public void testNavigationParticuliers() throws MalformedURLException {
        accueilPage.clickOnParticuliersMenuButton();
        expectedUrl = "https://www.maif.fr/";
        assert DriverTool.getDriver().getCurrentUrl().equals(expectedUrl);
    }

    @Tag("tc-002")
    @Test
    public void testNavigationProfessionnels() throws MalformedURLException {
        accueilPage.clickOnProfessionnelsMenuButton();
        expectedUrl = "https://www.maif.fr/professionnels";
        assert DriverTool.getDriver().getCurrentUrl().equals(expectedUrl);
    }

    @Tag("tc-003")
    @Test
    public void testNavigationEnseignants() throws MalformedURLException {
        accueilPage.clickOnEnseignantsMenuButton();
        expectedUrl = "https://www.maif.fr/enseignants";
        assert DriverTool.getDriver().getCurrentUrl().equals(expectedUrl);
    }

    @Test
    public void testNavigationAssociationsEtCollectivites() throws MalformedURLException {
        accueilPage.clickOnAssociationsEtcollictivitesMenuButton();
        expectedUrl = "https://www.maif.fr/associationsetcollectivites";
        assert DriverTool.getDriver().getCurrentUrl().equals(expectedUrl);
    }

}
