package pageObject;

import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static properties.Properties.BASE_URI;
import static properties.Properties.URL_PAGE;

public class AuthorizationPage extends BaseTest {

    private String urlPage = BASE_URI + URL_PAGE;
    private WebDriver driver;

    @FindBy(id = "login-input")
    private WebElement loginTextField;

    @FindBy(id = "password-input")
    private WebElement passwordTextField;

    @FindBy(id = "form_auth_button")
    private WebElement loginButton;

    public AuthorizationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Открытие стенда")
    public void goToAuthorizationPage() {
        driver.get(urlPage);
    }

    @Step("Вводим логин")
    public void fillInLogin(String loginText) {
        loginTextField.sendKeys(loginText);
    }

    @Step("Вводим пароль")
    public void fillInPassword(String passwordText) {
        passwordTextField.sendKeys(passwordText);
    }

    @Step("Клик по кнопке Войти")
    public void clickLoginButton() {
        loginButton.click();
    }

    public Boolean loginButtonInDisplayed() {
        if (loginButton.isDisplayed()) {
            return true;
        } else {
            return false;
        }
    }

    @Step("Проверка не успешного входа в ЛК")
    public void verificationOfAnSuccessfulLogin () {
        Assertions.assertEquals(true, authorizationPage.loginButtonInDisplayed());
    }
}
