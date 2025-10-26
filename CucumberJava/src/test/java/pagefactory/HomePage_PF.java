package pagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.junit.Assert;

public class HomePage_PF {

    WebDriver driver;

    // ---------- Mars Air UI Elements ----------
    @FindBy(id = "departing")
    WebElement departingDropdown;

    @FindBy(id = "returning")
    WebElement returningDropdown;

    @FindBy(xpath = "//input[@value='Search']")
    WebElement searchButton;

    @FindBy(xpath = "//*[contains(text(),'Call now on 0800 MARSAIR to book!')]")
    WebElement successMessage;

    @FindBy(xpath = "//*[contains(text(),'Sorry, there are no more seats available.')]")
    WebElement failureMessage;
    
    @FindBy(id="promotional_code")
    WebElement promotionalcodeTextbox;
    
    @FindBy(xpath = "//a[@href='/ClintonSim' and normalize-space(text())='MarsAir']")
    WebElement marsAirlogo;
    
    @FindBy(xpath = "//h2[text()='Welcome to MarsAir!']")
    WebElement welcometoMarsAirtext;
    
    @FindBy(xpath ="//*[contains(text(),'Sorry, code') and contains(text(),'is not valid')]")
    WebElement inavlidCodeMessage;
    
    @FindBy(xpath="//*[contains(text(),'Promotional code') and contains(text(),'used: 30% discount!')]")
    WebElement validCodeMesage;

    public HomePage_PF(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    /**Define actions */

    /** Select 'July' in the Departing drop down */
    public void selectDeparting() {
        Select select = new Select(departingDropdown);
        select.selectByVisibleText("July");
    }

    /** Select 'December (two years from now)' in the Returning drop down */
    public void selectReturning() {
        Select select = new Select(returningDropdown);
        select.selectByVisibleText("December (two years from now)");
    }
    
    /** Select 'July' in the Returning drop down */
    public void selectReturning1() {
        Select select = new Select(returningDropdown);
        select.selectByVisibleText("July");
    }

    /** Click the Search button */
    public void clickSearch() {
        searchButton.click();
    }

    /** customer enters a valid code */
    public void customerEntervalidcode() {
    	promotionalcodeTextbox.sendKeys("AF3-FJX-418");
 
    }
    

    /** customer enters a invalid code */
    public void customerEnterinvalidcode() {
    	promotionalcodeTextbox.sendKeys("vfdvfdvfd");
 
    }
    
    /** Click the Mars air logo */
    public void clickMarsairlogo() {
    	marsAirlogo.click();
    	}
    
    
    
    
    
    
    
    /** Verification Test */
    
    /** Verify the successful promo code used message */
    public void verifySuccessuseofpromocode () {
        String expectedText = "Promotional code AF3-FJX-418 used: 30% discount!";
        String actualText = validCodeMesage.getText().trim();
        Assert.assertEquals("Wrong message is displayed", expectedText, actualText);
        System.out.println("Success use of promo code message displayed: " + actualText);
    }
    

    /** Verify the unsuccessful promo code used message */
    public void verifyUnsuccessfulcode () {
        String expectedText = "Sorry, code vfdvfdvfd is not valid";
        String actualText = inavlidCodeMessage.getText().trim();
        Assert.assertEquals("Wrong message is displayed", expectedText, actualText);
        System.out.println("Success message displayed: " + actualText);
    }
    
    /** Verify the successful search message is displayed */
    public void verifySuccessMessage() {
        String expectedText = "Call now on 0800 MARSAIR to book!";
        String actualText = successMessage.getText().trim();
        Assert.assertEquals("Wrong message is displayed", expectedText, actualText);
        System.out.println("Success search of flights message displayed: " + actualText);
    }
    

    /** Verify the welcome to mars air text  is displayed */
    public void verifyWelcometomarsairtext() {
        String expectedText = "Welcome to MarsAir!";
        String actualText =welcometoMarsAirtext.getText().trim();
        Assert.assertEquals("Wrong message is displayed", expectedText, actualText);
        System.out.println("Welcome to mars air text message displayed: " + actualText);
    }
    
    /** Verify no more seats available  */
    public void verifyNoseatavailable() {
        String expectedText = "Sorry, there are no more seats available.";
        String actualText = failureMessage.getText().trim();
        Assert.assertEquals("Wrong message is displayed", expectedText, actualText);
        System.out.println("Fail to view available flights message dislayed" + actualText);
    }


}
