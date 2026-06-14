package app;

import java.util.List;
import java.util.Optional;

public class UserRepository {
    private final List<User> users = List.of(
            new User(1, "Iryna", "iryna@test.email"),
            new User(2, "Pavlo", "pavlo@test.email"),
            new User(3, "Natalia", "natalia@test.email"),
            new User(4, "Kris", "kris@test.email")
    );

    public Optional<User> findUserById(int id) {
        return users.stream().filter(user -> user.getId() == id).findFirst();
    }

    public Optional<User> findUserByEmail(String email) {
        return users.stream().filter(user -> user.getEmail().equals(email)).findFirst();
    }

    public Optional<List<User>> findAllUsers() {
        return Optional.of(users);
    }
}
