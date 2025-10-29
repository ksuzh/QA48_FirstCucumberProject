package com.ilcarro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "h1")
    WebElement homePageTitle;
    public HomePage isHomePageTitleDisplayed() {
        assert isElementDisplayed(homePageTitle);
        return this;
    }

    @FindBy(xpath = "//a[.='Log in']")
    WebElement loginLink;
    public LoginPage clickOnLoginData() {
        click(loginLink);
        return new LoginPage(driver);
    }

    @FindBy(xpath = "//a[.='let-car-work']")
    WebElement carWorkLink;
    public LetCarWorkPage clickOnLetCarWorkLink() {
        return new LetCarWorkPage(driver);
    }
}
