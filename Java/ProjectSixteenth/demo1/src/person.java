import java.util.Scanner;

public class person {
    static String login;
    static String confirmPassword;
    static String password;
    static String sym = "AaBbCcDdEeQqWwRrTtYyUuIiOoPpSsFfGgHhJjKkLlZzXxCcVvNnMm1234567890_";
    public person(String login,String password,String confirmPassword){
        this.login = login;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public static void checkPassword() throws WrongPasswordException {
        boolean y = true;
        char[] passwords = password.toCharArray();
        char[] syms = sym.toCharArray();
        if(password.length() > 20){
            throw new WrongPasswordException("Пароль больше 20 символов");
        }
        for(int k = 0; k < password.length();k++) {
            for (int c = 0; c < sym.length(); c++) {
                if (passwords[k] == syms[c]) {
                    y = false;
                }
            }
            if(y){
                throw new WrongPasswordException("Пароль не может иметь символ");
            }
            y = true;
        }

        }
    public static void checkLogin() throws WrongLoginException {
        boolean y = true;
        char[] logins = login.toCharArray();
        char[] syms = sym.toCharArray();
        if(login.length() > 20){
            throw new WrongLoginException("Логин больше 20 символов");
        }
        for(int k = 0; k < login.length();k++) {
            for (int c = 0; c < sym.length(); c++) {
                if (logins[k] == syms[c]) {
                    y = false;
                }
            }
            if(y){
                throw new WrongLoginException("Логин не может иметь символ");
            }
            y = true;
        }
    }
    public static void checkConfirm() throws WrongPasswordException {
        if(password.equals(confirmPassword)){
            System.out.println("Пароли совпадают");
        }
        else{
            throw new WrongPasswordException("Пароли не совпадают");
        }
    }
}
