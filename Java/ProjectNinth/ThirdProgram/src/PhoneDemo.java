public class PhoneDemo {
    public static void main(String[] args){
    Phone phone = new Phone("+375296752398","Xiaomi",45);
   // phone.getNumber();
   // phone.receiveCall("Alex","+375296752398");
    phone.sendMessage(new String[]{"+375296752398","+375645679345","+375442654598","+375679875576"});
    }
}
