package pageObject;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import properties.AttachmentScreen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.concurrent.TimeUnit;

public class BaseTest {

    public static AuthorizationPage authorizationPage;
    public static MainPage mainPage;
    public static AccountPage accountPage;
    public static WebDriver driver;
    public static AttachmentScreen attachmentScreen;

    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        authorizationPage = new AuthorizationPage(driver);
        mainPage = new MainPage(driver);
        accountPage = new AccountPage(driver);
        attachmentScreen = new AttachmentScreen();
    }

    @AfterAll
    public static void tearDown() {
      driver.quit();
    }

    //Генератор, который будет генерировать уникальный Login
    public Integer numberGenerated = 100 + (int) (Math.random() * 10000);
    public String userLogin = "autotest" + numberGenerated;
    public Integer userId = 437;

    public void executeQuery(String sql) {
        try {
            String url = "jdbc:postgresql://172.24.120.5:5432/postgres";
            String login = "root";
            String password = "root";
            Connection connection= DriverManager.getConnection(url, login, password);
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
        executeQuery("INSERT INTO nfaut.users (id, login, password) VALUES('"+ userId +"', '" + userLogin + "', " +
                "'$2a$10$/B3NGf9EK02/Zk41YhSime.KeHOkjpdeu0T6m1cx6sxyBw9MdFhM2')");
    }

    @AfterEach
    public void after() {
        executeQuery("DELETE FROM nfaut.users WHERE login = '" + userLogin + "'");
    }
}
