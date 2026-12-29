package pageObject;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.Before;
import properties.CreationNotesDTO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static properties.Properties.*;

public class RestWorkingNotesPage {

    public RequestSpecification requestSpecification;
    public ResponseSpecification responseSpecification;
    public CreationNotesDTO creationNotesDTO;
    public String token;

    @Before
    public void before() {
        JsonPath response = RestAssured.given()
                .formParam("username", "test_login7966")
                .formParam("password", "123")
                .get(BASE_URI + PATH_LOGIN)
                .jsonPath();

        token = response.get("access_token");
    }

    @Step("Открытие тестового стенда для создания заметки")
    public void createRequestSpecificationNotes(CreationNotesDTO creationNotesDTO){
        requestSpecification = new RequestSpecBuilder()
                .addHeader("Authorization", "Bearer " + token)
                .setBaseUri(BASE_URI)
                .setBasePath(PATH_NOTES)
                .build();
    }

    @Step("Создание заметки")
    public void createResponseSpecificationNotes(int status) {
        responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(201)
                .expectBody("[0].name", equalTo("Тестовое название"))
                .expectBody("[0].content", equalTo("Тестовое содержание"))
                .expectBody("[0].color", equalTo("#aecbfa"))
                .expectBody("[0].priority", equalTo(3))
                .build();
    }

    @Step("Редактирование заметки")
    public void editingRequestSpecificationNotes(CreationNotesDTO creationNotesDTO){
        requestSpecification = new RequestSpecBuilder()
                .addHeader("Authorization", "Bearer " + token)
                .setBaseUri(BASE_URI)
                .setBasePath(PUT_NOTES)
                .build();
    }

    @Step("Редактирование заметки")
    public void editingResponseSpecificationNotes(int status) {
        responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(204)
                .expectBody("[0].name", equalTo("Новое тестовое название"))
                .build();
    }

    @Step("Удаление заметки")
    public void deleteRequestSpecificationNotes(){
        requestSpecification = new RequestSpecBuilder()
                .addHeader("Authorization", "Bearer " + token)
                .setBaseUri(BASE_URI)
                .setBasePath(DEL_NOTES)
                .build();
    }

    public void deleteResponseSpecificationNotes(int status) {
        responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(204)
                .build();
    }

    @Step("Создание заметок со всем полями")
    public void postCreationNotes() {

        ArrayList<Map<String, String>> requestArray = new ArrayList<>();
        Map<String,String> requestBody = new HashMap<>();
        requestBody.put("name", "Тестовое название");
        requestBody.put("content", "Тестовое содержание");
        requestBody.put("color", "#aecbfa");
        requestBody.put("priority", "3");
        requestArray.add(requestBody);

        RestAssured.given(requestSpecification)
                .log().all()
                .body(requestArray)
                .contentType(ContentType.JSON)
                .post()
                .then().log().all()
                .spec(responseSpecification);
    }

    @Step("Частичное редактирование заметки")
    public void putEditingNotes() {

        ArrayList<Map<String, String>> requestArray = new ArrayList<>();
        Map<String,String> requestBody = new HashMap<>();
        requestBody.put("name", "Новое тестовое название");
        requestArray.add(requestBody);

        RestAssured.given(requestSpecification)
                .log().all()
                .body(requestArray)
                .contentType(ContentType.JSON)
                .put()
                .then().log().all()
                .spec(responseSpecification);
    }

    @Step("Удаление заметки")
    public void delNotes() {
        RestAssured.given(requestSpecification)
                .log().all()
                .contentType(ContentType.JSON)
                .delete()
                .then().log().all()
                .spec(responseSpecification);
    }
}
