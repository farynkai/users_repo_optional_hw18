package app;

public class Main {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();

        repo.findUserById(2).ifPresent(Main::printUser);
        repo.findUserByEmail("natalia@test.email").ifPresent(Main::printUser);

        repo.findAllUsers().ifPresent(users ->
                System.out.println("Total users: " + users.size())
        );
    }

    private static void printUser(User user) {
        System.out.println("User found: " + user);
    }
}
