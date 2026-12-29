package pojo;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class User {

    private String login;
    private String password;
    private String email;
    private List<Role> roles;

    public void setDefaultRoles() {
        Role defaultRole = new Role();
        defaultRole.setId("2");
        defaultRole.setName("ROLE_USER");

        List<Role> defaultListRole = new ArrayList<>();
        defaultListRole.add(defaultRole);

        this.roles = defaultListRole;
    }

    public User generateUser() {
        int numberGenerated = 100 + (int) (Math.random() * 10000);

        //генерация нового юзера newUser
        User newUser = new User();
        newUser.setLogin("test_login" + numberGenerated);
        newUser.setPassword("123");
        newUser.setEmail("test" + numberGenerated + "@login.ru");
        newUser.setDefaultRoles();
        return newUser;
    }
}
