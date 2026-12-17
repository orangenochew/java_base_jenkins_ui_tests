package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import pages.components.CalendarComponent;
import pages.components.ResultComponent;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RegistrationBoxPage {
    CalendarComponent calendar = new CalendarComponent();
    ResultComponent resultComponent = new ResultComponent();

    //Elements
    public SelenideElement firstNameInput = $("#firstName");
    public SelenideElement lastNameInput = $("#lastName");
    public SelenideElement userEmailInput = $("#userEmail");
    public SelenideElement genderCheckBox = $("#genterWrapper");
    public SelenideElement userNumberInput = $("#userNumber");
    public SelenideElement hobbiesCheckBox = $("#hobbiesWrapper");
    public SelenideElement subjectInput = $(".subjects-auto-complete__input");
    public SelenideElement uploadPictureButton = $("#uploadPicture");
    public SelenideElement currentAddressInput = $("#currentAddress");
    public SelenideElement submitButton = $("#submit");
    public SelenideElement stateCityContainer = $("#stateCity-wrapper");
    public SelenideElement stateSelect = $("#state");
    public SelenideElement citySelect = $("#city");
    public SelenideElement outputResults = $(".table-responsive");


    //Actions
    @Step("Open registration page /automation-practice-form\"")
    public RegistrationBoxPage openPage () {
        open("/automation-practice-form");
        return this;
    }

    @Step("Type first name \"{value}\"")
    public RegistrationBoxPage typeFirstName (String value) {
        firstNameInput.setValue(value);
        return this;
    }

    @Step("Type last name \"{value}\"")
    public RegistrationBoxPage typeLastName (String value) {
        lastNameInput.setValue(value);
        return this;
    }

    @Step("Type user email \"{value}\"")
    public RegistrationBoxPage typeUserEmail (String value) {
        userEmailInput.setValue(value);
        return this;
    }

    @Step("Set gender \"{value}\"")
    public RegistrationBoxPage setGender (String value) {
        genderCheckBox.$(byText(value)).click();
        return this;
    }

    @Step("Type user number \"{value}\"")
    public RegistrationBoxPage typeUserNumber (String value) {
        userNumberInput.setValue(value);
        return this;
    }

    @Step("Set date od birth")
    public RegistrationBoxPage setDateOfBirth (String day, String month, String year) {
        $("#dateOfBirthInput").click();
        calendar.setDate(day,month,year);
        return this;
    }

    @Step("Set hobbies")
    public RegistrationBoxPage setHobbies (String value) {
        hobbiesCheckBox.$(byText(value)).click();
        return this;
    }

    @Step("Set subjects")
    public RegistrationBoxPage setSubjects (String value) {
        subjectInput.setValue(value).pressEnter();
        return this;
    }

    @Step("Upload picture \"{value}\"")
    public RegistrationBoxPage uploadPicture (String value) {
        uploadPictureButton.uploadFromClasspath(value);
        return this;
    }

    @Step("Type current address")
    public RegistrationBoxPage typeCurrentAddress (String value) {
        currentAddressInput.setValue(value);
        return this;
    }

    @Step("Set state")
    public RegistrationBoxPage setState (String value) {
        stateSelect.click();
        stateCityContainer.$(byText(value)).click();
        return this;
    }

    @Step("Set city")
    public RegistrationBoxPage setCity (String value) {
        citySelect.click();
        stateCityContainer.$(byText(value)).click();
        return this;
    }

    @Step("Set state and city")
    public RegistrationBoxPage setStateAndCity (String state, String city) {
        setState(state);
        setCity(city);
        return this;
    }

    @Step("Click submit")
    public RegistrationBoxPage submitForm () {
        submitButton.click();
        return this;
    }

    @Step("Check modal window")
    public RegistrationBoxPage checkModalWindow () {
        $(".modal-dialog").should(appear);
        $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
        return this;
    }

    @Step("Check that result is visible")
    public RegistrationBoxPage checkOutput () {
        outputResults.shouldBe(visible);
        return this;
    }

    @Step("Check that result is not visible")
    public RegistrationBoxPage checkOutputIsNotVisible() {
        outputResults.shouldNotBe(visible);
        return this;
    }

    @Step("Check that field \"{key}\" has result \"{value}\"")
    public RegistrationBoxPage checkTable (String key, String value) {
        resultComponent.checkTable(key,value);
        return this;
    }




}
