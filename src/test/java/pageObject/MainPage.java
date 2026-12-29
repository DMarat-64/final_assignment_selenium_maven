package pageObject;

import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static pageObject.BaseTest.mainPage;

public class MainPage {

    private WebDriver driver;

    @FindBy(id = "logout-btn")
    private WebElement logoutButton;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Проверка успешного входа в ЛК")
    public void verificationSuccessfulLogin () {
        Assertions.assertEquals(true, mainPage.logoutButtonIsDisplayed());
    }

    public Boolean logoutButtonIsDisplayed() {
        if (logoutButton.isDisplayed()) {
            return true;
        } else {
            return false;
        }
    }

    @FindBy(xpath="//div[contains(@id, 'note-container')]")
    private List<WebElement> checksNotes;

    //Проверяем кол-во заметок на странице
    public List<WebElement> checksAllNotes(){
        return checksNotes;
    }

    @FindBy(xpath="//img[starts-with(@id,'note-edit-btn')]")
    private List<WebElement> buttonEditing;

    //Находим все кнопки редактирования
    public List<WebElement> allButtonEditing(){
        return buttonEditing;
    }

    @Step("Находим все кнопки редактирования и изменяем")
    public void editingAllNotes () {
        String newTitle = "Рандомный заголовок ";
        String newContent = "Ничего существенного ";

        List<WebElement> editButtons = mainPage.allButtonEditing();

        for (int i = 0; i < editButtons.size(); i++) {
            editButtons.get(i).click();
            mainPage.clearTitle();
            mainPage.inputNewTitle(newTitle + i);
            mainPage.clearContent();
            mainPage.inputNewContent(newContent + i);
            mainPage.clickButtonOk();
        }
    }

    //Клик по кнопке создания заметки
    @FindBy(className="Card_containerNew__adAai")
    private WebElement creatNote;

    @Step("Клик по кнопке создания заметки")
    public void clickCreateNote() {creatNote.click();}

    @FindBy(id="note-modal-title-new_empty")
    private WebElement inputTitle;

    @Step("Ввод заголовка")
    public void inputTitleNote(String Title) {inputTitle.sendKeys(Title);}

    @FindBy(id="note-modal-content-new_empty")
    private WebElement inputContent;

    @Step("Ввод содержания")
    public void inputContentNote(String content) {inputContent.sendKeys(content);}

    @FindBy(id="note-modal-save-btn-new_empty")
    private WebElement buttonNote;

    @Step("Клик создания заметки")
    public void clickButtonNote() {buttonNote.click();}

    @FindBy(xpath="//div[contains(@id,'note-modal-title')]")
    private WebElement fieldTitle;

    @Step("Очистить поле заголовка")
    public void clearTitle() {fieldTitle.clear();}

    @Step("Ввод нового заголовка")
    public void inputNewTitle(String newTitle) {fieldTitle.sendKeys(newTitle);}

    @FindBy(xpath="//div[contains(@id,'note-modal-content')]")
    private WebElement fieldContent;

    @Step("Очистить поле содержания")
    public void clearContent() {fieldContent.clear();}

    @Step("Ввод нового содержания")
    public void inputNewContent(String newContent) {fieldContent.sendKeys(newContent);}

    @FindBy(xpath="//button[contains(@id,'note-modal-save-btn')]")
    private WebElement buttonOk;

    @Step("Клик по кнопке ОК")
    public void clickButtonOk() {buttonOk.click();}

    @FindBy(xpath="//img[starts-with(@id,'note-delete-btn')]")
    private WebElement buttonDelete;

    @Step("Клик по кнопке удалить")
    public void clickButtonDelete(){buttonDelete.click();}

    //Клик по кнопке ОК
    @FindBy(xpath="//button[@type='button' and contains(@class, 'btn-primary') and .='Да']")
    private WebElement buttonDeleteOk;

    @Step("Удаление заметки")
    public void clickButtonDeleteNote() {buttonDeleteOk.click();}

    //Проверяем кол-во заметок на странице
    private int countNote() {
        List<WebElement> notes = mainPage.checksAllNotes();
        return notes.size();
    }

    @Step("Находим все кнопки удаления")
    public void deleteAllNotes () {

        String Title = "Тестовый заголовок ";

        for (int i = 0; i < 3; i++) {
            if (countNote() == 3)
                break;
            mainPage.clickCreateNote();
            mainPage.inputTitleNote(Title + i);
            mainPage.clickButtonNote();
        }

        int i = countNote();
        while (i!=0) {
            mainPage.clickButtonDelete();
            mainPage.clickButtonDeleteNote();
            i = countNote();
        }
    }
}
