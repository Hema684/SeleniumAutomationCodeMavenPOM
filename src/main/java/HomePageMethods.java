import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;git

public class HomePageMethods {
    WebDriver driver;
//WebElement userNameLocator = driver.findElement(By.id("username"));
   //instead of using driver from above one we are using Findby here we have id so we are placing id if we have class we
   // need to keep class if we have CSS we need to keep css if it is xpath we need to keep xpath
    @FindBy(id="username")
    WebElement userNameLocator;

    public HomePageMethods(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    public void submitusernameandpwd(String username, String password)
    {
        /*WebElement userNameLocator = driver.findElement(By.id("username"));//for understanding i left this instead
        userNameLocator.sendKeys(username);  of writing all simply calling here individual methods in this method ie
        driver.findElement(By.id("password")).sendKeys(password); username,pwd,click
        driver.findElement(By.id("submit")).click();*/

        enterusername(username);
        enterpw(password);
        submitclick();
    }

    public boolean ValidateTheVisibilityOfUserName(){
        boolean visibility=userNameLocator.isDisplayed();
        return visibility;
    }

    public void enterusername(String username) {
       // WebElement userNameLocator = driver.findElement(By.id("username"));
        userNameLocator.sendKeys(username);
    }

    public void enterpw(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    public void submitclick() {
        driver.findElement(By.id("submit")).click();
    }


}
