package ui;

import org.junit.jupiter.api.*;
import pageObject.BaseTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@DisplayName(value = "Проверка создания заметок в ЛК через БД")
public class CreatingNotesInBDTest extends BaseTest {

    private String login = "login2612";
    private String password = "2612";
    private Integer userId = 434;
    private Integer id = 2356;

    public void executeQuery(String sql) {
        try {
            String url = "jdbc:postgresql://172.24.120.5:5432/postgres";
            String login = "root";
            String password = "root";
            Connection connection = DriverManager.getConnection(url, login, password);
            try {
                Statement statement = connection.createStatement();
                statement.executeUpdate(sql);
                statement.close();
            } finally {
                connection.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @BeforeEach
    public void before() {
        executeQuery("INSERT INTO nfaut.notes (id, user_id, name, content, priority) VALUES('" + id + "', '" + userId + "', " +
                "'Добавленная заметка через БД', 'Тоже добавил через БД', 1)");
    }

    @AfterEach
    public void after() {
        executeQuery("DELETE FROM nfaut.notes WHERE id = '" + id + "'");
    }

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Д/з - Тест проверка заголовка заметки")
    public void checkTitleTest() {
        authorizationPage.goToAuthorizationPage();
        authorizationPage.fillInLogin(login);
        authorizationPage.fillInPassword(password);
        authorizationPage.clickLoginButton();
        mainPage.verificationSuccessfulLogin();
        accountPage.receivingTextVerification();
        attachmentScreen.makeScreenshot(driver);
    }
}
