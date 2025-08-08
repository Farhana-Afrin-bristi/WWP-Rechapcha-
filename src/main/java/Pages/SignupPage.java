package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignupPage {

    private WebDriver driver;
    private WebDriverWait wait;



    public SignupPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    //Perform signup
    public void signUp(){
        WebElement firstName = driver.findElement(By.id("first_name"));
        firstName.sendKeys("Afia");
        WebElement lastName = driver.findElement(By.id("last_name"));
        lastName.sendKeys("Afrin");
        WebElement companyName = driver.findElement(By.id("company"));
        companyName.sendKeys("MediusWare Limited");
        WebElement companyAddress = driver.findElement(By.id("company_address"));
        companyAddress.sendKeys("Shia Mosjid");
        WebElement companyPhone = driver.findElement(By.name("phone"));
        companyPhone.sendKeys("01780506841");
        WebElement companyMail = driver.findElement(By.name("email"));
        companyMail.sendKeys("abc@gmail.com");
        WebElement city = driver.findElement(By.name("company_city"));
        city.sendKeys("Mohammadpur");
        WebElement zip = driver.findElement(By.id("company_zipcode"));
        zip.sendKeys("5220");
        WebElement nextButton = driver.findElement(By.xpath("//div[@class='form-section section1 active']//button[@type='button'][normalize-space()='Next']"));
        nextButton.click();



        WebElement setUsername = driver.findElement(By.name("uname"));
        setUsername.sendKeys("Afia");
        WebElement setPassword = driver.findElement(By.name("passwd1"));
        setPassword.sendKeys("Password");
        WebElement setConfirmPassword = driver.findElement(By.name("passwd2"));
        setConfirmPassword.sendKeys("Password");
        WebElement nextButton2 = driver.findElement(By.xpath("//div[@class='form-section section2 active']//button[@type='button'][normalize-space()='Next']"));
        nextButton2.click();


        WebElement nextButton3 = driver.findElement(By.xpath("//div[@class='form-section section3 active']//button[@type='button'][normalize-space()='Next']"));
        nextButton3.click();

        WebElement iframe = driver.findElement(By.xpath("//iframe[contains(@src, 'recaptcha')]"));
        driver.switchTo().frame(iframe);

// Now locate the checkbox inside iframe
        WebElement checkbox = driver.findElement(By.id("recaptcha-anchor"));
        checkbox.click();

// Switch back to main content after
        driver.switchTo().defaultContent();





//        public void selectStateByIndex(int index){
//            WebElement stateName = driver.findElement(By.id("company_state"));
//            Select select = new Select(stateName);
//            select.selectByIndex(index);
        }
        }


