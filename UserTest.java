public class UserTest {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        User userTest = new User("Pedro", 17);

        userRepository.signUser(userTest);

    }
}
