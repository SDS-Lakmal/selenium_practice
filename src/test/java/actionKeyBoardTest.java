import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class actionKeyBoardTest {

    private static final Logger log = LoggerFactory.getLogger(actionKeyBoardTest.class);

    WebDriver driver;

    @BeforeTest
    public void chromeSetUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void keyBoardWithChrome(){
        driver.get("https://www.google.com/");
        Actions action = new Actions(driver);
        WebElement chromeSearchBar = driver.findElement(By.id("APjFqb"));
        //type welcome and select welcome
        action.sendKeys("Welcome").keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).keyUp(Keys.DELETE).perform();

        //type capital on search bar
        action.keyDown(Keys.SHIFT).sendKeys("welcome").keyUp(Keys.SHIFT).perform();

        //another way with shift
//        action.keyDown(chromeSearchBar, Keys.SHIFT)
//                .sendKeys("sanjula")
//                .perform();


    }


@Test

public void keyBordList(){
    driver.get("https://leafground.com/list.xhtml");
    List<WebElement> selectedList =  driver.findElements(By.xpath("//ul[@aria-label='From']/li"));
    Actions action2 = new Actions(driver);

//    action2.keyUp(Keys.CONTROL)
//            //.click(selectedList.get(0))
//            .click(selectedList.get(1))
//            .click(selectedList.get(2))
//            .click(selectedList.get(3)).perform();

    //another way using loop

    action2.keyDown(Keys.CONTROL);

            for(int i = 0 ; i <= 6 ; i ++){
                action2.click(selectedList.get(i)).perform();
            }

}


}
