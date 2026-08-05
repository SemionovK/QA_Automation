package start;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class HomeWork_2 {
    WebDriver driver = new ChromeDriver();

    @Test
    public void iLCarroTests(){
        driver.get("https://icarro-v1.netlify.app");
        driver.manage().window().maximize();
        pause(2000);

        WebElement cityInput = driver.findElement(By.xpath("//input[@id='city']"));
        cityInput.click();
        pause(2000);

        WebElement searchLink = driver.findElement(By
                .xpath("//a[contains(@class,'navigation-link') and contains(@class,'active')]"));
        searchLink.click();
        pause(2000);

        WebElement dateInput = driver.findElement(By.xpath("//input[@id='dates']"));
        dateInput.click();
        pause(2000);

        driver.navigate().refresh();
        pause(2000);

        WebElement letCarWorkLink = driver.findElement(By.xpath("//a[@href='/let-car-work']"));
        Actions actions = new Actions(driver);
        actions.scrollToElement(letCarWorkLink).perform();
        pause(2000);
        letCarWorkLink.click();
        pause(2000);

        WebElement modelInput = driver.findElement(By.xpath("//input[@name='model']"));
        modelInput.click();
        pause(2000);

        WebElement gearInput = driver.findElement(By
                .xpath("//div[@class='select-container']//select[@name='gear']"));
        gearInput.click();
        pause(2000);

        WebElement gearOptions = driver.findElement(By.xpath("//select[@name='gear']/option[2]"));
        gearOptions.click();
        pause(2000);

        WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit']"));
        btnSubmit.click();
        pause(2000);

        WebElement romeLink = driver.findElement(By
                .xpath("//div[contains(@class,'top-cities')]/a[1]"));
        actions.scrollToElement(romeLink).perform();
        pause(2000);
        romeLink.click();
        pause(2000);

        WebElement joinNowBtn = driver.findElement(By
                .xpath("//div[contains(@class,'banner-right')]/button"));
        actions.scrollToElement(joinNowBtn).perform();
        pause(2000);
        joinNowBtn.click();
        pause(2000);

        WebElement dateBtn = driver.findElement(By.xpath("//*[contains(@class,'date-icon')]"));
        dateBtn.click();
        pause(2000);

        driver.navigate().refresh();
        pause(2000);

        WebElement yallaBtn = driver.findElement(By
                .xpath("//button[contains(@class,'btn') and contains(@class,'btn--primary')]"));
        yallaBtn.click();
        pause(2000);

        WebElement fbLink = driver.findElement(By.xpath("//a[@href='https://www.facebook.com/']"));
        actions.scrollToElement(fbLink).perform();
        pause(2000);
        fbLink.click();
        pause(2000);

        driver.quit();
    }

    public void pause(int time){
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
