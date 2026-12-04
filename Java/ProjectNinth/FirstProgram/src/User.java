public class User {
    String login;
    String password;
    User(String log, String pass){
        login = log;
        password = pass;
    }
    String getPassword(){
        char c = password.charAt(0);
        int d = password.length()-1;
        String r = "*";
        for(int i = 0; i < d; i++){
            r=r+"*";
        }
        return Character.toString(c)+r;
    }
    String getLogin(){
        return login;
    }
}
