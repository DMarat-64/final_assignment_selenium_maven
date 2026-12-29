package ui;

import org.junit.jupiter.api.*;
import pageObject.BaseTest;

@DisplayName(value = "Проверка авторизации в ЛК через БД")
public class AuthorizationTest extends BaseTest {

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Проверка успешной авторизации в ЛК")
    public void checkTitleTest() {
        try {
            authorizationPage.goToAuthorizationPage();
            authorizationPage.fillInLogin(userLogin);
            authorizationPage.fillInPassword("2612");
            authorizationPage.clickLoginButton();
            mainPage.verificationSuccessfulLogin();
        } catch (Exception e) {
            attachmentScreen.makeScreenshot(driver);
            throw e;
        }
    }

    @Test
    @Tag("Негативный")
    @DisplayName(value = "Проверка невалидного пароля")
    public void testLoginWithInvalidPassword() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin(userLogin);
        authorizationPage.fillInPassword("4444");
        authorizationPage.clickLoginButton();
        authorizationPage.verificationOfAnSuccessfulLogin();
        attachmentScreen.makeScreenshot(driver);
    }

    @Test
    @Tag("Негативный")
    @DisplayName(value = "Тест проверка невалидного логина")
    public void testLoginWithInvalidLogin() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin("Test_login_invalid");
        authorizationPage.fillInPassword("2612");
        authorizationPage.clickLoginButton();
        authorizationPage.verificationOfAnSuccessfulLogin();
        attachmentScreen.makeScreenshot(driver);
    }
}
