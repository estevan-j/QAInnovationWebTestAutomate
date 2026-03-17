package com.nttdata.steps;

import com.nttdata.page.LoginPage;
import org.openqa.selenium.WebDriver;

public class LoginSteps {

    private WebDriver driver;

    public LoginSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void typeEmail(String email) {
        driver.findElement(LoginPage.userInput).sendKeys(email);
    }

    public void typePassword(String password) {
        driver.findElement(LoginPage.passInput).sendKeys(password);
    }

    public void login() {
        driver.findElement(LoginPage.loginButton).click();
    }

    public void ingresoEmailYClave(String user, String password) {
        typeEmail(user);
        typePassword(password);
        login();
    }

    public boolean existeErrorLogin() {
        return !driver.findElements(LoginPage.alertError).isEmpty();
    }
}
