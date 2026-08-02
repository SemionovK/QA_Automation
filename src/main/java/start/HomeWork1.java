package start;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HomeWork1 {
    WebDriver driver = new ChromeDriver();

    @Test
    public void ilCarroTests(){
        driver.get("https://icarro-v1.netlify.app");
        driver.manage().window().maximize();
        pause(2000);

        WebElement cityInput = driver.findElement(By.cssSelector("input[id='city']"));
        cityInput.click();
        pause(2000);

        WebElement searchLink = driver.findElement(By.cssSelector(".navigation-link.active"));
        searchLink.click();
        pause(2000);

        WebElement dateInput = driver.findElement(By.id("dates"));
        dateInput.click();
        pause(2000);

        WebElement letCarWorkLink = driver.findElement(By.cssSelector("a[href='/let-car-work']"));
        letCarWorkLink.click();
        pause(2000);

        WebElement modelInput = driver.findElement(By.name("model"));
        modelInput.click();
        pause(2000);

        WebElement gearInput = driver.findElement(By.cssSelector("div.select-container select[name='gear']"));
        gearInput.click();
        pause(2000);

        WebElement gearOptions = driver.findElement(By.cssSelector("select[name='gear'] option:nth-child(2)"));
        gearOptions.click();
        pause(2000);

        WebElement btnSubmit = driver.findElement(By.cssSelector("button[type='submit']"));
        btnSubmit.click();
        pause(2000);

        WebElement romeLink = driver.findElement(By.cssSelector("div.top-cities a:first-child"));
        romeLink.click();
        pause(2000);

        WebElement joinNowBtn = driver.findElement(By.cssSelector("div.banner-right button"));
        joinNowBtn.click();
        pause(2000);

        WebElement dateBtn = driver.findElement(By.cssSelector(".date-icon"));
        dateBtn.click();
        pause(2000);

        driver.navigate().refresh();
        pause(2000);

        WebElement yallaBtn = driver.findElement(By.cssSelector("button.btn.btn--primary"));
        yallaBtn.click();
        pause(2000);

        WebElement fbLink = driver.findElement(By.cssSelector("*[href='https://www.facebook.com/']"));
        fbLink.click();
        pause(2000);

        driver.quit();
    }

    @Test
    public void phoneBookTests(){
        driver.get("https://telranedu.web.app/home");
        driver.manage().window().maximize();
        pause(2000);

        WebElement aboutLink = driver.findElement(By.cssSelector("div.navbar-component_nav__1X_4m a:nth-child(3)"));
        aboutLink.click();
        pause(2000);

        WebElement loginLink = driver.findElement(By.cssSelector("div.navbar-component_nav__1X_4m a:last-child"));
        loginLink.click();
        pause(2000);

        WebElement emailInput = driver.findElement(By.cssSelector("*[placeholder='Email']"));
        emailInput.click();
        pause(2000);

        WebElement passwordInput = driver.findElement(By.cssSelector("form input:nth-child(2)"));
        passwordInput.click();
        pause(2000);

        WebElement btnLogin = driver.findElement(By.cssSelector("button[name='login']"));
        btnLogin.click();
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
