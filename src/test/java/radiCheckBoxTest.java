import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class radiCheckBoxTest {

    WebDriver driver;

    @BeforeMethod
    public void openLinkTestPage(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

     @Test
    //find default radio button using badic
    public void testRadioButton(){
        driver.get("https://leafground.com/radio.xhtml");

       Boolean chromeRadioOption = driver.findElement(By.id("j_idt87:console2:0")).isSelected();
       Boolean FirefoxRadioOption = driver.findElement(By.id("j_idt87:console2:1")).isSelected();
       Boolean SafariRadioOption = driver.findElement(By.id("j_idt87:console2:2")).isSelected();
       Boolean EdgeRadioOption = driver.findElement(By.id("j_idt87:console2:3")).isSelected();

        if (chromeRadioOption) {
            WebElement chromeTest = driver.findElement(By.xpath("//label[@for='j_idt87:console2:0']"));
            String chromeTestValue = chromeTest.getText();
            System.out.println(chromeTestValue);
        } else if (FirefoxRadioOption) {
           WebElement FirefoxTest = driver.findElement(By.xpath("//label[@for='j_idt87:console2:1']"));
           String FirefoxTestValue = FirefoxTest.getText();
            System.out.println(FirefoxTestValue);
       } else if (SafariRadioOption) {
            WebElement SafariTest = driver.findElement(By.xpath("//label[@for='j_idt87:console2:1']"));
            String SafariTestValue = SafariTest.getText();
            System.out.println(SafariTestValue);
        } else if (EdgeRadioOption) {
            WebElement EdgeTest = driver.findElement(By.xpath("//label[@for='j_idt87:console2:1']"));
            String EdgeiTestValue = EdgeTest.getText();
            System.out.println(EdgeiTestValue);
        }
         //select the age group only if not selected
         WebElement myAgeGroup =  driver.findElement (By.id("j_idt87:age:0"));
         boolean check = myAgeGroup.isSelected();
         if(!check){
             driver.findElement(By.xpath("//label[@for='j_idt87:age:0']"));
         }
    }


    //find default radio button using advance way
   /* @Test
    public void testRadioButtonFind(){
        List<WebElement> radioElement = driver.findElements(By.xpath("//table[@id='j_idt87:console2']//td//input"));
        int radioElementSize = radioElement.size();
        System.out.println("Radio count is : " + radioElementSize);

        int index = -1;

        for(WebElement radioElementFind:radioElement){
            index++;
            driver.findElements(By.xpath("//label[@for='j_idt87:console2:1 : ' + index+ " "]"));
            String defaltRadioButton = radioElementFind.getText();
            System.out.println("Default radio button is : " +defaltRadioButton);
        }*/

    //select wanted checkbox and varify those chechboxes selected status
    @Test
    public void checkBox(){
        List <WebElement> listOfCheckBoxes= driver.findElements(By.xpath("//table[@id='j_idt87:basic']//label"));
        for (WebElement element :listOfCheckBoxes){
            if(!(element.getText().equals("Others")))
            element.click();
        }

        for(int i = 0; i <= listOfCheckBoxes.size(); i++ ){
            boolean boxStatus = driver.findElement(By.xpath("//table[@id='j_idt87:basic']//input["+ i +"]")).isSelected();
            System.out.println("Check Box : " + i + "Status" + boxStatus);
        }
    }
 }


