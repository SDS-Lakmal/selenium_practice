import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class alertTest {

    WebDriver driver;

    @BeforeTest
    public void openLinkTestPage(){
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    }

    @Test
    //alert simple dialog
    public void alert(){
        driver.get("https://leafground.com/alert.xhtml");
        driver.findElement(By.id("j_idt88:j_idt91")).click();
        Alert switchToAlert = driver.switchTo().alert();
        switchToAlert.accept();

        //Alert (Confirm Dialog)
        WebElement selectButton = driver.findElement(By.id("j_idt88:j_idt93"));
        selectButton.click();
        Alert goToAlert = driver.switchTo().alert();
        goToAlert.dismiss();

        //Alert (Prompt Dialog)
        WebElement getButton = driver.findElement(By.id("j_idt88:j_idt104"));
        getButton.click();
        Alert getChatBox = driver.switchTo().alert();
        String message = goToAlert.getText();
        System.out.println("Alert Message: " + message);
        goToAlert.sendKeys("Lakmal");
        goToAlert.accept();

    }
}
