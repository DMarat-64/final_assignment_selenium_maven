package rest;

import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import pageObject.RestWorkingNotesPage;

@DisplayName(value = "Работа с заметками")
public class WorkingNotesTest extends RestWorkingNotesPage {

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Создание заметки со всеми обязательными параметрами")
    public void creatingNotesWithFieldsTest() {
        createRequestSpecificationNotes(creationNotesDTO);
        createResponseSpecificationNotes(201);
        postCreationNotes();
    }

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Редактирование заметки - Request method 'PUT' not supported")
    public void editingNotesWithFieldsTest() {
        editingRequestSpecificationNotes(creationNotesDTO);
        editingResponseSpecificationNotes(204);
        putEditingNotes();
    }

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Архивирование заметки")
    public void deleteNotesTest() {
        deleteRequestSpecificationNotes();
        deleteResponseSpecificationNotes(204);
        delNotes();
    }
}
