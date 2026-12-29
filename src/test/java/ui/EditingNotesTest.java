package ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pageObject.BaseTest;

@DisplayName(value = "Проверка редактирования созданных заметок в ЛК")
public class EditingNotesTest extends BaseTest {

    String login = "login1";
    String password = "passTest";

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Редактирование заголовка и содержания в созданных заметках")
    public void testEditing() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin(login);
        authorizationPage.fillInPassword(password);
        authorizationPage.clickLoginButton();
        mainPage.verificationSuccessfulLogin();
        mainPage.editingAllNotes();
    }
}
