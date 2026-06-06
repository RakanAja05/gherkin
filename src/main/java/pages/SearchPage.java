package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {
    private WebDriver driver;

    public SearchPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    //locator
    By searchBar = By.id("sb_form_q");
    By searchForm = By.id("sb_form");

    public void enterQuery(String query) {
        sendKeys(searchBar,query);
    }

    public void submitForm() {
        driver.findElement(searchForm).submit();
    }

}
