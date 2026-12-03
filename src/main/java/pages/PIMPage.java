package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage extends BasePage {
    private final By pimHeader = By.cssSelector(".oxd-topbar-header-breadcrumb-module");
    private final By employeeNameInput = By.xpath("//label[text()='Employee Name']/../following-sibling::div//input");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By tableRows = By.cssSelector(".oxd-table-body .oxd-table-card");
    private final By noRecordsMessage = By.xpath("//span[text()='No Records Found']");
    private final By loadingSpinner = By.cssSelector(".oxd-loading-spinner");

    public PIMPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnPIMPage() {
        return waitForUrlContains("/pim/viewEmployeeList") && isElementVisible(pimHeader);
    }

    public void searchEmployeeByName(String name) {
        type(employeeNameInput, name);
        click(searchButton);
        waitForElementToDisappear(loadingSpinner);
    }

    public boolean hasResults() {
        return isElementVisible(tableRows);
    }

    public boolean isNoRecordsDisplayed() {
        return isElementVisible(noRecordsMessage);
    }
}