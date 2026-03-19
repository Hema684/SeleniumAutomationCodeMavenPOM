import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Homepage {
    WebDriver driver;

    @BeforeMethod
    public void loginpage() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        Thread.sleep(3000);

    }
//i am uncommenting here bcoz i added this code under page(HomePageMethods)
   /* public void submitusernameandpwd(String username, String password) {
        /*WebElement userNameLocator = driver.findElement(By.id("username"));//for understanding i left this instead
        userNameLocator.sendKeys(username);  of writing all simply calling here individual methods in this method ie
        driver.findElement(By.id("password")).sendKeys(password); username,pwd,click
        driver.findElement(By.id("submit")).click();*/

        enterusername(username);
        enterpw(password);
        submitclick(); }

    /*public void enterusername(String username) {
        WebElement userNameLocator = driver.findElement(By.id("username"));
        userNameLocator.sendKeys(username);
    }

    public void enterpw(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    public void submitclick() {
        driver.findElement(By.id("submit")).click();
    }*/


    @Test(groups = "login")
    public void ValidateLoginUsingPositiveCredentials() throws InterruptedException {
        HomePageMethods HPG=new HomePageMethods(driver);
       // submitusernameandpwd( "student","Password123");
        HPG.submitusernameandpwd("username","password");
        Thread.sleep(3000);
        String actualTitle = driver.getTitle();
        String expctedTitle = "Logged In Successfully | Practice Test Automation";
        Assert.assertEquals(actualTitle, expctedTitle);driver.close();
    }


    //Regression Test
    @Test(groups = "regression")
    public void ValidateLoginUsingNegativeCredentials() throws InterruptedException {
        //submitusernameandpwd( "student1","Password123");
        HomePageMethods HPG=new HomePageMethods(driver);
        HPG.submitusernameandpwd("username","password");
        Thread.sleep(30000);
        String actualErrorMsg = driver.findElement(By.id("error")).getText();
        String expectedErrorMsg = "Your username is invalid!";
        Assert.assertEquals(actualErrorMsg, expectedErrorMsg);

    }


//Regression Test

    @Test(groups = "regression password incorrect")
    public void ValidateLoginUsingNegativeCredentialspassword() throws InterruptedException {
        //submitusernameandpwd( "student","Password1234");
        HomePageMethods HPG=new HomePageMethods(driver);
        HPG.submitusernameandpwd("username","password");
        Thread.sleep(3000);
        //  Capture the error message displayed
        String actualErrorMsg1 = driver.findElement(By.id("error")).getText();
        // Expected message
        String expectedErrorMsg1 = "Your password is invalid!";
        // Validate using TestNG assertion
        Assert.assertEquals(actualErrorMsg1, expectedErrorMsg1);

    }

    @Test(groups = "login click on home")
    public void ValidateLoginUsingPositiveCredentials1() throws InterruptedException {
        //submitusernameandpwd( "student","Password123");
        HomePageMethods HPG=new HomePageMethods(driver);
        HPG.submitusernameandpwd("username","password");
        Thread.sleep(3000);
        String actualTitle = driver.getTitle();
        String expctedTitle = "Logged In Successfully | Practice Test Automation";
        Assert.assertEquals(actualTitle, expctedTitle);
        driver.findElement(By.linkText("HOME")).click();
        Thread.sleep(3000);
        String actualHomeText = driver.findElement(By.cssSelector(".post-title")).getText();
        String expectedHomeText="Hello";
        Assert.assertEquals(actualHomeText, expectedHomeText);

    }
    @AfterMethod
    public void closebrowser(){
        driver.quit();
    }

}




