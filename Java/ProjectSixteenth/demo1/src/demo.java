import java.util.Scanner;

public class demo {
    public static void main(String[] args){
        try {
            person person = new person("qwerty;", "123qwerty", "1234qwerty");
            person.checkPassword();
            person.checkConfirm();
            person.checkLogin();
        }
        catch (WrongPasswordException e){
            System.out.println(e);
        }

        catch(NullPointerException e){
            System.out.println(e);
        }
        catch (WrongLoginException e){
            System.out.println(e);
        }
    }
}
