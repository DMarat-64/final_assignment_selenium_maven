package ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pageObject.BaseTest;

@DisplayName(value = "Проверка создания заметок в ЛК")
public class CreatingNotesTest extends BaseTest {

    String login = "login1";
    String password = "passTest";

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Создание заметки с заголовком и содержанием")
    public void createNoteTitleContent() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin(login);
        authorizationPage.fillInPassword(password);
        authorizationPage.clickLoginButton();
        mainPage.verificationSuccessfulLogin();
        accountPage.clickNewNote();
        accountPage.fillInTitle("Важное название");
        accountPage.fillInContent("Новое содержание");
        accountPage.clickButton();
        accountPage.verificationTitleNotes();
    }

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Создание заметки только с заголовком")
    public void createNoteTitle() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin(login);
        authorizationPage.fillInPassword(password);
        authorizationPage.clickLoginButton();
        mainPage.verificationSuccessfulLogin();
        accountPage.clickNewNote();
        accountPage.fillInTitle("Только название");
        accountPage.clickButton();
        accountPage.verificationTitleNotes();
    }

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Создание заметки только с содержанием")
    public void createNoteContent() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin(login);
        authorizationPage.fillInPassword(password);
        authorizationPage.clickLoginButton();
        mainPage.verificationSuccessfulLogin();
        accountPage.clickNewNote();
        accountPage.fillInContent("Только содержание");
        accountPage.clickButton();
        accountPage.verificationTitleNotes();
    }

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Тест Д/З создание 3 заметок, название + описание")
    public void createNoteAndEditing() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin(login);
        authorizationPage.fillInPassword(password);
        authorizationPage.clickLoginButton();
        mainPage.verificationSuccessfulLogin();
        accountPage.createNotes();
    }
}
