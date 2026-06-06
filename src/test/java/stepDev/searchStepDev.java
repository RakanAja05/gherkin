package stepDev;

import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.AfterAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.ResultPage;
import pages.SearchPage;

public class searchStepDev {
    static WebDriver driver;
    SearchPage search;
    @BeforeAll
    public static void before_or_after_all()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
    @Given("User is on the search page")
    public void navigateToSearchPage()
    {
        driver.get("https://www.bing.com/");
    }
    @When("User search for a {string}")
    public void search(String query)
    {
        search = new SearchPage(driver);
        search.enterQuery(query);
        search.submitForm();
    }
    @Then("User redirected to the result page")
    public void searchSuccess()
    {
        ResultPage result = new ResultPage(driver);
        String title = result.getPageTitle();;
    }

    @And("User click search")
    public void userClickSearch() {
        search.submitForm();
    }

    @When("User write a query")
    public void userWriteAQuery() {
        search = new SearchPage(driver);
        search.enterQuery("soobin");
    }


}
