package demo;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    // TODO: Write Test Cases Here

     public void testCase01(){
     //Description: Verify that the Stack Overflow homepage URL contains 'stackoverflow.'
     System.out.println("Start Test case: testCase01");
     driver.get("https://stackoverflow.com/");
     String text=driver.getCurrentUrl();
     if(text.contains("stackoverflow.")){
        System.out.println("Test case passed");
     }
     else{
        System.out.println("Test case failed");
     }
     System.out.println("end Test case: testCase01");
     }

     
     public void testCase02(){
     //Description: Search for a programming topic and confirm that relevant results are displayed.
     System.out.println("Start Test case: testCase02"); 
     boolean flag=true;
     WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
     WebElement searchBox=driver.findElement(By.xpath("//input[@name='q']"));
     searchBox.sendKeys("Python list comprehension"+Keys.ENTER);
     wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='s-post-summary--content-excerpt']")));
     List<WebElement> context=driver.findElements(By.xpath("//div[@class='s-post-summary--content-excerpt']"));
     for(WebElement elt:context){
        String text=elt.getText();
       
       if(!text.toLowerCase().contains("python")&&!text.toLowerCase().contains("comprehension")&&!text.toLowerCase().contains("list")){    
        flag=false;
        break;         
       }
     }
     if(flag){
       System.out.println("Test case passed"); 
     }
     else{
        System.out.println("Test case failed");
     }
     System.out.println("end Test case: testCase02");
     }

     public void testCase03(){
        //Description: Check that filtering by a specific tag displays questions tagged with that term.
        System.out.println("Start Test case: testCase03"); 
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        boolean flag=true;
        driver.get("https://stackoverflow.com/");
        WebElement tag=driver.findElement(By.xpath("//a[@href='/tags']"));
        tag.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("javascript")));
        WebElement jScript=driver.findElement(By.linkText("javascript"));
        jScript.click();

        List<WebElement> tags=driver.findElements(By.xpath("//div[@class='s-post-summary--meta']/div/ul/li[1]/a"));

        for(WebElement elt:tags){
            String text=elt.getText();
            if(!text.equalsIgnoreCase("javascript")){
                flag=false;
                break;
            }
        }
        if(flag){
           System.out.println("Test case passed");  
        }
        else{
          System.out.println("Test case failed");  
        }
        System.out.println("end Test case: testCase03");
     }

     public void testCase04(){
        //Description: Verify that sorting questions by "Score" displays the most upvoted questions first.
        System.out.println("Start Test case: testCase04"); 
        boolean flag=true;
        WebElement questions=driver.findElement(By.xpath("(//a[@href='/questions'])[1]"));
        questions.click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@role='button'])[1]")));
        WebElement filter=driver.findElement(By.xpath("(//button[@role='button'])[1]"));
        filter.click();
        WebElement score=driver.findElement(By.xpath("//label[text()='Highest score']/preceding-sibling::div/input"));
        score.click();
        WebElement apply=driver.findElement(By.xpath("//button[text()='Apply filter']"));
        apply.click();
        List<WebElement> votes=driver.findElements(By.xpath("//span[text()='votes']/preceding-sibling::span"));
        WebElement vote=votes.get(0);
        int v=Integer.parseInt(vote.getText());
        for(WebElement elt:votes){
            String text=elt.getText();
            if(!(v>=Integer.parseInt(text))){
                flag=false;
                break;
            }   
        }
        if(flag){
            System.out.println("Test case passed");   
        }
        else{
            System.out.println("Test case failed");  
        }
        System.out.println("end Test case: testCase04");
     }


}
