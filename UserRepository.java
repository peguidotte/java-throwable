public class UserRepository {

    public void signUser(User user) {
        if(user.getAge() < 18) throw new RuntimeException("Age must to be greater then 18");
    }
}
