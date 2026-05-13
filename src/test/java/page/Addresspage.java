package page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
public class Addresspage {
    WebDriver driver;
    public Addresspage(WebDriver driver) {

        this.driver = driver;
    }
    By myAccount = By.xpath("//span[text()='My Account']");
    By login = By.linkText("Login");
    By email = By.id("input-email");
    By password = By.id("input-password");
    By loginButton = By.xpath("//input[@value='Login']");
    By addressBook = By.linkText("Address Book");
    By newAddress = By.linkText("New Address");
    By firstName = By.id("input-firstname");
    By lastName = By.id("input-lastname");
    By address1 = By.id("input-address-1");
    By city = By.id("input-city");
    By postcode = By.id("input-postcode");
    By country = By.id("input-country");
    By region = By.id("input-zone");
    By continueButton = By.xpath("//input[@value='Continue']");
    By successMessage = By.xpath("//div[contains(text(),'Your address has been successfully added')]");

    public void loginApplication() {

        driver.findElement(myAccount).click();
        driver.findElement(login).click();
        driver.findElement(email).sendKeys("mala123@gmail.com");
        driver.findElement(password).sendKeys("Arthimalu");
        driver.findElement(loginButton).click();
    }

    public void navigateToAddressBook() {

        driver.findElement(addressBook).click();

        driver.findElement(newAddress).click();
    }
    public void fillAddressForm(String fname,
                                String lname,
                                String addr,
                                String cityName,
                                String post,
                                String countryName,
                                String regionName) {

        driver.findElement(firstName).sendKeys(fname);
        driver.findElement(lastName).sendKeys(lname);
        driver.findElement(address1).sendKeys(addr);
        driver.findElement(city).sendKeys(cityName);
        driver.findElement(postcode).sendKeys(post);
        Select countryDropdown = new Select(driver.findElement(country));
        countryDropdown.selectByVisibleText(countryName);
        Select regionDropdown = new Select(driver.findElement(region));
        regionDropdown.selectByVisibleText(regionName);
        driver.findElement(continueButton).click();
    }
    public boolean verifyAddressAdded() {

        return driver.findElement(successMessage).isDisplayed();
    }
}