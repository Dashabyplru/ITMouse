public class User1 {
    private String login;
    private String password;

    public User1(String s, String s1) {
        this.login = s;
        this.password = s1;
    }
    public void createQuery(){
        final String num = "+375299066935";
        class Query {
            public void printToLog() {
                System.out.println("Пользователь с логином " + login + " , паролем " + password + " и номером " + num + " просит запрос");
            }
        }
        Query query = new Query();
        query.printToLog();
    }

    public static void main (String[]args){
        User1 user = new User1("ksksmyrm","qwerty5");
        user.createQuery();
    }
}

