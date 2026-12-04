public class UserDemo {
    public static void main(String[] args){
        User user = new User("MichaelJackson", "MyMichaelJackson");
        System.out.println("Login - "+user.getLogin());
        System.out.println("Password - "+user.getPassword());
    }
}
