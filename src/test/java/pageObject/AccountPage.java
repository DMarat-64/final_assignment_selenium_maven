package pageObject;

import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static pageObject.BaseTest.accountPage;
import static pageObject.BaseTest.mainPage;

public class AccountPage {

    private WebDriver driver;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    //Получение текст из заголовка заметки
    @FindBy(xpath = "//p[starts-with(@id,'note-title')]")
    private WebElement titleTextNote;

    public String receiveTextNote() {
        return titleTextNote.getText();
    }

    @Step("Проверка созданной заметки по заголовку")
    public void verificationTitleNotes () {
        //Получение текст из заголовка заметки
        String titleText = accountPage.receiveTextNote();
        //Проверка что заголовок имеет ожидаемое значение
        Assertions.assertEquals("Важное название", titleText, "Неверный заголовок заметки");
    }

    @Step("Проверка созданной заметки")
    public void receivingTextVerification () {
        //Получение текст из заголовка заметки
        String titleText = accountPage.receiveTextNote();
        //Проверка что заголовок имеет ожидаемое значение
        Assertions.assertEquals("Добавленная заметка через БД", titleText, "Неверный заголовок заметки");
    }

    @FindBy(className = "Card_containerNew__adAai")
    private WebElement creatingNewNote;

    @Step("Клик по заголовку заметки")
    public void clickNewNote() {creatingNewNote.click(); }

    @FindBy(id = "note-modal-title-new_empty")
    private WebElement titleNewText;

    @Step("Ввод заголовка")
    public void fillInTitle(String titleText) {
        titleNewText.sendKeys(titleText);
    }

    @FindBy(id = "note-modal-content-new_empty")
    private WebElement contentNewText;

    @Step("Ввод содержания")
    public void fillInContent(String contentText) {
        contentNewText.sendKeys(contentText);
    }

    @FindBy(id = "note-modal-save-btn-new_empty")
    private WebElement clickButtonOk;

    @Step("Клик по кнопке ОК")
    public void clickButton() {
        clickButtonOk.click();
    }

    //Проверяем кол-во заметок на странице
    private int countNote() {
        List<WebElement> notes = mainPage.checksAllNotes();
        return notes.size();
    }

    @Step("Создание 3 заметок, название + содержание")
    public void createNotes(){
        String title = "Тестовый заголовок ";
        String content = "Текст заметки содержания ";

        for (int i = 0; i < 3; i++) {
            if (countNote() == 3)
                break;
            mainPage.clickCreateNote();
            mainPage.inputTitleNote(title + i);
            mainPage.inputContentNote(content + i);
            mainPage.clickButtonNote();
        }
    }
}
