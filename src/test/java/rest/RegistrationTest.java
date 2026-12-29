package rest;

import pageObject.RestAuthorizationPage;
import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import properties.UserCreationDTO;

@DisplayName(value = "Проверка регистрации")
public class RegistrationTest extends RestAuthorizationPage {

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Проверка регистарции только с обязательными полями")
    public void registrationWithRequiredFieldsTest() {
        //Создание DTO
        userCreationDTO = UserCreationDTO.builder()
                .login(newUser.getLogin())
                .password(newUser.getPassword())
                .build();

        createRequestSpecificationRegistration(userCreationDTO);
        createResponseSpecificationRegistration(201);
        postRegistration();
    }

    @Test
    @Tag("Позитивный")
    @DisplayName(value = "Проверка регистарции со всеми полями")
    public void registrationWithAllFieldsTest() {
        //Создание DTO
        userCreationDTO = UserCreationDTO.builder()
                .login(newUser.getLogin())
                .password(newUser.getPassword())
                .email(newUser.getEmail())
                .roles(newUser.getRoles())
                .build();

        createRequestSpecificationRegistration(userCreationDTO);
        createResponseSpecificationRegistration(201);
        postRegistration();
    }

    @Test
    @Tag("Негативный")
    @DisplayName(value = "Проверка регистарции только с отправкой логина")
    public void registrationOnlyWithLoginTest() {
        //Создание DTO
        userCreationDTO = UserCreationDTO.builder()
                .login(newUser.getLogin())
                .build();

        createRequestSpecificationRegistration(userCreationDTO);
        createResponseSpecificationRegistration(500);
        postRegistrationFail("Password is required");
    }

    @Test
    @Tag("Негативный")
    @DisplayName(value = "Проверка регистарции только с отправкой пароля")
    public void registrationOnlyWithPasswordTest() {
        //Создание DTO
        userCreationDTO = UserCreationDTO.builder()
                .password(newUser.getPassword())
                .build();

        createRequestSpecificationRegistration(userCreationDTO);
        createResponseSpecificationRegistration(500);
        postRegistrationFail("Login is required");
    }
}
