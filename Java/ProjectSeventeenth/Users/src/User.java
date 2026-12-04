public class User {
    private String login;
    private String password;

    public User(String s, String s1) {
        this.login = s;
        this.password = s1;
    }

    public class Query{
        public void printToLog(){
            System.out.println("Пользователь с логином "+login+" и паролем "+password+" просит запрос");
        }
    }
    public void createQuery(){
        Query query = new Query();
        query.printToLog();
    }
    public static void main(String[] args){
        //1
        User user = new User("ksksmyrm","1234qwe");
        user.createQuery();
        //2
        user.new Query().printToLog();
        //3
        new User("ksksmyrm1","1234qwe").new Query().printToLog();

    }
}
