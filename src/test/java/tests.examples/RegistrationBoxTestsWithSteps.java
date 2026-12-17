package tests.examples;


import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.logevents.SelenideLogger.step;
import static tests.examples.testdata.TestData.*;

@Story("Registration form")
public class RegistrationBoxTestsWithSteps extends TestBase {

    @Test
    @DisplayName("Successful Registration")
    void successfulAllFillFormTest () {

        step("Open registration page", () ->
            resgistrationBoxPage.openPage());

        step("Fill registration form", () -> {
            resgistrationBoxPage.typeFirstName(firstName)
                .typeLastName(lastName)
                .typeUserEmail(userEmail)
                .setGender(gender)
                .typeUserNumber(userNumber)
                .setDateOfBirth(dayOfBirth,monthOfBirth,yearOfBirth)
                .setHobbies(hobbies)
                .setSubjects(subject)
                .uploadPicture(picture)
                .typeCurrentAddress(currentAddress)
                .setStateAndCity(userState, userCity)
                .submitForm();
        });

        step("Check form results", () -> {
            resgistrationBoxPage.checkModalWindow()
                    .checkOutput()
                    .checkTable("Student Name", firstName + " " + lastName)
                    .checkTable("Student Email", userEmail)
                    .checkTable("Gender", gender)
                    .checkTable("Mobile", userNumber)
                    .checkTable("Date of Birth", dayOfBirth + " " + monthOfBirth + "," + yearOfBirth)
                    .checkTable("Subjects", subject)
                    .checkTable("Hobbies", hobbies)
                    .checkTable("Picture", picture)
                    .checkTable("Address", currentAddress)
                    .checkTable("State and City", userState + " " + userCity);
        });
    }

    @Test
    @DisplayName("Successful Registration, required fields only")
    void successfulRequiredFillFormTest () {

        step("Open registration page", () ->
            resgistrationBoxPage.openPage());

        step("Fill registration form", () -> {
            resgistrationBoxPage.typeFirstName(firstName)
                    .typeLastName(lastName)
                    .setGender(gender)
                    .typeUserNumber(userNumber)
                    .submitForm();
        });

        step("Check form results", () -> {
            resgistrationBoxPage.checkModalWindow()
                    .checkOutput()
                    .checkTable("Student Name", firstName + " " + lastName)
                    .checkTable("Gender", gender)
                    .checkTable("Mobile", userNumber);
        });
    }

    @Test
    @DisplayName("Unsuccessful Registration, first name is empty")
    void negativeFirstNameIsNull () {

        step("Open registration page", () ->
            resgistrationBoxPage.openPage());

        step("Fill registration form", () -> {
            resgistrationBoxPage.typeLastName(lastName)
                    .setGender(gender)
                    .typeUserNumber(userNumber)
                    .submitForm();
        });


        step("Check form results", () ->
            resgistrationBoxPage.checkOutputIsNotVisible());
    }

    @Test
    @DisplayName("Unsuccessful Registration, gender is empty")
    void negativeGenderIsNull () {
        step("Open registration page", () ->
            resgistrationBoxPage.openPage());

        step("Fill registration form", () -> {
                    resgistrationBoxPage.typeFirstName(firstName)
                            .typeLastName(lastName)
                            .typeUserNumber(userNumber)
                            .submitForm();
        });

        step("Check form results", () ->
            resgistrationBoxPage.checkOutputIsNotVisible());
    }

    @Test
    @DisplayName("Unsuccessful Registration, mobile number is empty")
    void negativeMobNumberIsNull() {
        step("Open registration page", () ->
            resgistrationBoxPage.openPage());

        step("Fill registration form", () -> {
            resgistrationBoxPage.typeFirstName(firstName)
                    .typeLastName(lastName)
                    .setGender(gender)
                    .submitForm();
        });

        step("Check form results", () ->
            resgistrationBoxPage.checkOutputIsNotVisible());
    }



}

