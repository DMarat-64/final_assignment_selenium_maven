package ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pageObject.BaseTest;

@DisplayName(value = "Проверка удаления заметок в ЛК")
public class DeleteNotesTest extends BaseTest {

    String login = "login1";
    String password = "passTest";

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Удаление всех заметок, а если нет их то сначала создать")
    public void testDelete() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin(login);
        authorizationPage.fillInPassword(password);
        authorizationPage.clickLoginButton();
        mainPage.verificationSuccessfulLogin();
        mainPage.deleteAllNotes();
    }
}
