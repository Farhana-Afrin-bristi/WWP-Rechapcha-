package Base;

import Pages.SignupPage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    WebDriver driver;
    SignupPage signUp;

    // Setup method to start browser and open page
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://windowwarepro.com/index.php?command=signup_page");

        signUp = new SignupPage(driver);
        signUp.signUp();

        // Wait a bit for reCAPTCHA to load
        Thread.sleep(3000);

        // Inject JS to replace site key
        replaceRecaptchaSiteKey(driver);

        // Wait for manual CAPTCHA solve or auto pass if using test keys
        System.out.println("Waiting 60 seconds to solve reCAPTCHA manually if needed...");
        Thread.sleep(60000);

       // driver.quit();
    }

    private void replaceRecaptchaSiteKey(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Replace the site key in reCAPTCHA container
        String replaceKeyScript =
                "var recaptchaDiv = document.querySelector('.g-recaptcha');" +
                        "if(recaptchaDiv) {" +
                        "  recaptchaDiv.setAttribute('data-sitekey', '6LeIxAcTAAAAAJcZVRqyHh71UMIEGNQ_MXjiZKhI');" +
                        "  console.log('Site key replaced');" +
                        "} else {" +
                        "  console.log('reCAPTCHA element not found');" +
                        "}";

        js.executeScript(replaceKeyScript);

        // Remove existing reCAPTCHA iframes to force reload
        String removeIframeScript =
                "var iframes = document.querySelectorAll('iframe[src*=\"recaptcha\"]');" +
                        "iframes.forEach(function(iframe){ iframe.remove(); });";

        js.executeScript(removeIframeScript);

        // Reload reCAPTCHA API script to render new widget with updated key
        String reloadRecaptchaScript =
                "var recaptchaScript = document.createElement('script');" +
                        "recaptchaScript.src = 'https://www.google.com/recaptcha/api.js';" +
                        "recaptchaScript.async = true;" +
                        "recaptchaScript.defer = true;" +
                        "document.head.appendChild(recaptchaScript);";

        js.executeScript(reloadRecaptchaScript);
    }

    // Main method - entry point
    public static void main(String[] args) throws InterruptedException {
        BaseTest test = new BaseTest();
        test.setUp();
    }
}

