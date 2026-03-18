import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {
   @Test(groups = "login")
    public void ValidateLoginUsingPositiveCredentials() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        Thread.sleep(3000);

        WebElement userNameLocator = driver.findElement(By.id("username"));
        userNameLocator.sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();

        String actualTitle = driver.getTitle();
        String expctedTitle = "Logged In Successfully | Practice Test Automation";
        Assert.assertEquals(actualTitle, expctedTitle);
//        Assert.assertNotEquals(actualTitle,expctedTitle);
        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(actualURL, expectedURL);

        Boolean displayedStatus = driver.findElement(By.cssSelector(".post-title")).isDisplayed();
        Assert.assertTrue(displayedStatus);

        String successfullmessage = driver.findElement(By.cssSelector(".post-title")).getText();
        String expectedmsg = "Logged In Successfully";
        Assert.assertEquals(successfullmessage, expectedmsg);

        Boolean logOutVisibility = driver.findElement(By.linkText("Log out")).isDisplayed();
        Assert.assertTrue(logOutVisibility);
        driver.close();
    }


    //Regression Test

    @Test(groups = "regression")
    public void ValidateLoginUsingNegativeCredentials() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        Thread.sleep(3000);

        WebElement userNameLocator = driver.findElement(By.id("username"));
        userNameLocator.sendKeys("student1");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();


        String actualErrorMsg = driver.findElement(By.id("error")).getText();
        String expectedErrorMsg = "Your username is invalid!";
        Assert.assertEquals(actualErrorMsg, expectedErrorMsg);

    }


//Regression Test

    @Test(groups = "regression password incorrect")
    public void ValidateLoginUsingNegativeCredentialspassword() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        Thread.sleep(3000);

       WebElement userNameLocator1 = driver.findElement(By.id("username"));
        userNameLocator1.sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password1234");
        driver.findElement(By.id("submit")).click();

        //  Capture the error message displayed
        String actualErrorMsg1 = driver.findElement(By.id("error")).getText();

// Expected message
        String expectedErrorMsg1 = "Your password is invalid!";

// Validate using TestNG assertion
        Assert.assertEquals(actualErrorMsg1, expectedErrorMsg1);

    }

    @Test(groups = "login click on home")
    public void ValidateLoginUsingPositiveCredentials1() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        Thread.sleep(3000);

        WebElement userNameLocator3 = driver.findElement(By.id("username"));
        userNameLocator3.sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();

        String actualTitle = driver.getTitle();
        String expctedTitle = "Logged In Successfully | Practice Test Automation";
        Assert.assertEquals(actualTitle, expctedTitle);
        driver.findElement(By.linkText("HOME")).click();
        Thread.sleep(3000);
        String actualHomeText = driver.findElement(By.cssSelector(".post-title")).getText();
        String expectedHomeText="Hello";
        Assert.assertEquals(actualHomeText, expectedHomeText);

    }
}




