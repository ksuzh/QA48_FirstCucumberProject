package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import com.ilcarro.pages.LetCarWorkPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import static com.ilcarro.pages.BasePage.driver;

public class LetCarWorkSteps {

    @And("User clicks on Let car work link")
    public void click_on_let_car_work_link() {
        new HomePage(driver).clickOnLetCarWorkLink();
    }

    @And("User fills all fields")
    public void fill_all_fields() {
        new LetCarWorkPage(driver).fillCityField("Tel Aviv");
        new LetCarWorkPage(driver).fillMakeField("Mazda");
        new LetCarWorkPage(driver).fillModelField("xy");
        new LetCarWorkPage(driver).fillYearField("2024");
        new LetCarWorkPage(driver).fillFuelField("Hybrid");
        //new LetCarWorkPage(driver).selectWDField();
        new LetCarWorkPage(driver).fillSeatsField("4");
        new LetCarWorkPage(driver).fillCarClassField("cs2");
        new LetCarWorkPage(driver).fillPriceField("500");
        new LetCarWorkPage(driver).downloadPhoto();

    }

    @And("User clicks on Submit button")
    public void click_on_submit_button() {
        new LetCarWorkPage(driver).clickOnSubmitButton();

    }

    @Then("User verifies car is submitted")
    public void verifies_car_is_submitted() {

    }
}
