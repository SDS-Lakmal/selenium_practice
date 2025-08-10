import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import javax.lang.model.element.Element;
import java.util.List;

public class dropDownTest {
    WebDriver driver;

    @BeforeMethod
    public void openLinkTestPage(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testDropDown(){
        driver.get("https://leafground.com/select.xhtml;jsessionid=node0271muvn2bbqt6i0qam164o8b3465717.node0");
        WebElement droupDown = driver.findElement(By.xpath("//select[@class='ui-selectonemenu']"));
        Select select = new Select(droupDown);
        select.selectByIndex(1);
        select.selectByVisibleText("Playwright");
        select.selectByIndex(3);
        select.selectByVisibleText("Cypress");

        //get the number of droupdown option
        List<WebElement> listOfOption = select.getOptions();
        int size = listOfOption.size();
        System.out.println("Number of options : " + size);

        //print droup down option
        for(WebElement element :listOfOption){
            System.out.println(element.getText());
        }

        // use sendkeys to select dropdown vlue
        droupDown.sendKeys("Cypress");

        //selecting value in a boostrap droup down
        WebElement droupDown2 = driver.findElement(By.id("j_idt87:country_label"));
        droupDown2.click();

        List<WebElement> listOfDroupDown = driver.findElements(By.xpath("//ul[@id='j_idt87:country_items']/li"));
        for(WebElement element :listOfDroupDown) {
            String elementValue = element.getText();

            if (elementValue.equals("USA")) {
                element.click();
                break;
            }


        }

        }
    @Test
    public void googleSearchDroupDown(){
        driver.get("https://www.google.com/");
        driver.findElement(By.name("q")).sendKeys("palitha");
        List<WebElement> googleSearchList = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@class='wM6W7d WggQGd']"));
        System.out.println(googleSearchList.size());
        for(WebElement element :googleSearchList){
            System.out.println(element.getText());

            if(element.equals("Palitha Thewarapperuma"));
            element.click();
            break;

        }

    }

}

