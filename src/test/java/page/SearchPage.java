package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchPage {

    WebDriver driver;
    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }
    By searchBox = By.name("search");
    By searchButton = By.xpath("//button[@class='btn btn-default btn-lg']");
    By products = By.xpath("//div[@class='product-thumb']");
    public void enterSearch(String product) {
        driver.findElement(searchBox).sendKeys(product);
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }
    public boolean isProductDisplayed() {
        List<WebElement> productList = driver.findElements(products);

        return productList.size() > 0;
    }
}