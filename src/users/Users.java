package users;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// criação de classe do usuario, optei por usar metodos estaticos para nao precisar instanciar a classe
public class Users {
    private final String userId;
    private final String name;
    private final String email;
    private final String password;
    public static List<Users> usersList = new ArrayList<>();

    private Users(String name, String email, String password) {
            this.userId = UUID.randomUUID().toString();
            this.name = name;
            this.email = email;
            this.password = password;
    }

    public static Users login(String name, String password) {
        return usersList.stream().filter(u -> u.getName().equalsIgnoreCase(name)
                && u.getPassword().equalsIgnoreCase(password))
                .findFirst()
                .orElse(null);
    }

    public static boolean register(String name, String password, String email) {
        if (!existByEmail(email))
        {
            Users user = new Users(name, email, password);
            addUserList(user);
            return true;
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

    public String getId() {
        return this.userId;
    }

    public static boolean existByEmail(String email) {
        return usersList.stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public static void addUserList(Users user) {
        usersList.add(user);
    }
}
