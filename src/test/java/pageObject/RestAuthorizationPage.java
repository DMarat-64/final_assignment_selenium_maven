package pageObject;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.Before;
import pojo.User;
import properties.UserCreationDTO;

import static org.hamcrest.Matchers.equalTo;
import static properties.Properties.BASE_URI;
import static properties.Properties.PATH_REGISTRATION;

public class RestAuthorizationPage {

    public RequestSpecification requestSpecification;
    public ResponseSpecification responseSpecification;
    public UserCreationDTO userCreationDTO;
    public User newUser;

    @Before
    public void before() {
        //Генерируем нового пользователя
        newUser = new User();
        newUser = newUser.generateUser();
    }

    public void createRequestSpecificationRegistration(UserCreationDTO userCreationDTO){
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setBasePath(PATH_REGISTRATION)
                .setContentType(ContentType.JSON)
                .setBody(userCreationDTO)
                .build();
    }

    public void createResponseSpecificationRegistration(int status) {
        responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(status)
                .build();
    }

    public void postRegistration() {
        RestAssured.given(requestSpecification).log().all()
                .post()
                .then().log().all().spec(responseSpecification);
    }

    public void postRegistrationFail(String message) {
        RestAssured.given(requestSpecification).log().all()
                .post()
                .then().log().all().spec(responseSpecification)
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("registration_error_schema.json"))
                .body("level", equalTo("ERROR")
                        , "message", equalTo(message));
    }
}
