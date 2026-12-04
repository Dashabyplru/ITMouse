public class User2 {
    private static String login;
    private static String password;

    public User2(String s, String s1) {
        this.login = s;
        this.password = s1;
    }
    public static class Query{
        public void printToLog(){
            System.out.println("Пользователь с логином "+ login +" и паролем "+ password +" просит запрос");
        }
    }

    public static void main(String[] args){
        User2.Query query = new User2.Query();
        query.printToLog();
    }
}
