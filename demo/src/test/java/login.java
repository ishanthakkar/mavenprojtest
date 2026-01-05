import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class login {
  WebDriver driver;
  String userName;
  String password;
  WebDriverWait wait;
  @BeforeTest
  public void setup() {
    driver = new ChromeDriver();
    
    driver.get("https://practicetestautomation.com/practice-test-login/");
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement mainsection = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("main-container"))
);
    WebElement loginSection = mainsection.findElement(By.id("login"));
    List<WebElement> listItems = loginSection.findElements(By.tagName("li"));
    userName= loginSection.findElement( By.xpath("//li[contains(text(),'Use next credentials')]//b[1]")
).getText();
 password= loginSection.findElement( By.xpath("//li[contains(text(),'Use next credentials')]//b[2]")
).getText();
    List<String> itemsArray = new ArrayList<>();

    for (WebElement item : listItems) {
    itemsArray.add(item.getText().trim());
}
//System.out.println(itemsArray);

  }
  @Test
  public void verifyInvaliduserNameErrorMessage() {
    WebElement usernameField = driver.findElement(By.id("username"));
    WebElement passwordField = driver.findElement(By.id("password"));
    WebElement submitButton = driver.findElement(By.id("submit"));
    
    usernameField.sendKeys("invalidUser");
    passwordField.sendKeys(password);
    submitButton.click();
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement errorMessage = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("error"))
);
    String actualErrorText = errorMessage.getText();
     String expectedErrorText = "Your username is invalid!";
     Assert.assertEquals(actualErrorText, expectedErrorText,
                "Error message text does not match!");

        System.out.println("Test Passed: Correct error message displayed.");
  }
  @Test
  public void verifyInvalidPasswordErrorMessage() {
    WebElement usernameField = driver.findElement(By.id("username"));
    WebElement passwordField = driver.findElement(By.id("password"));
    WebElement submitButton = driver.findElement(By.id("submit"));
    
    usernameField.sendKeys(userName);
    passwordField.sendKeys("invalidPass");
    submitButton.click();
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement errorMessage = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("error")));
    String actualErrorText = errorMessage.getText();
     String expectedErrorText = "Your password is invalid!";
     Assert.assertEquals(actualErrorText, expectedErrorText,
                "Error message text does not match!");

        System.out.println("Test Passed: Correct error message displayed.");
  }
  @Test 
  public void verifySuccessfulLogin() {
    WebElement usernameField = driver.findElement(By.id("username"));
    WebElement passwordField = driver.findElement(By.id("password"));
    WebElement submitButton = driver.findElement(By.id("submit"));
    
    usernameField.sendKeys(userName);
    passwordField.sendKeys(password);
    submitButton.click();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(
    ExpectedConditions.urlToBe("https://practicetestautomation.com/logged-in-successfully/"));
    WebElement message = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("p.has-text-align-center strong"))
);

String successMessage = message.getText();
    Assert.assertEquals(successMessage,
        "Congratulations student. You successfully logged in!",
        "Success message mismatch!");
  }
  @AfterTest 
  public void teardown() {
    if (driver != null) {
      driver.quit();
    }
  }
}