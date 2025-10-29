package com.ilcarro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class LetCarWorkPage extends BasePage {
    public LetCarWorkPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "city")
    WebElement cityField;
    public LetCarWorkPage fillCityField(String city) {
        Select select = new Select(cityField);
        select.selectByVisibleText(city);
        return this;
    }

    @FindBy(css = "[name='manufacture']")
    WebElement manufactureField;
    public LetCarWorkPage fillMakeField(String manufacture) {
        type(manufactureField, manufacture);
        return this;
    }

    @FindBy(css = "[name='model']")
    WebElement modelField;
    public LetCarWorkPage fillModelField(String model) {
        type(modelField, model);
        return this;
    }

    @FindBy(css = "[name='year']")
    WebElement yearField;
    public LetCarWorkPage fillYearField(String year) {
        type(yearField, year);
        return this;
    }

    @FindBy(css = "[name='fuel']")
    WebElement fuelField;
    public LetCarWorkPage fillFuelField(String fuel) {
        Select select = new Select(fuelField);
        select.selectByVisibleText(fuel);
        return this;
    }

    @FindBy(css = "[name='seats']")
    WebElement seatsField;
    public LetCarWorkPage fillSeatsField(String seats) {
        type(seatsField, "");
        return this;
    }

    @FindBy(css = "[name='carClass']")
    WebElement carClassField;
    public LetCarWorkPage fillCarClassField(String carClass) {
        type(carClassField, carClass);
        return this;
    }

    @FindBy(css = "[name='pricePerDay']")
    WebElement priceField;
    public LetCarWorkPage fillPriceField(String price) {
        type(priceField, price);
        return this;
    }
}
