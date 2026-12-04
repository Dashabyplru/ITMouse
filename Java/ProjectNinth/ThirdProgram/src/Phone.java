public class Phone {
    String number;
    String model;
    int weight;
    String name;
    public Phone(String number, String model ,int weight){
        this(number, model);
        this.weight = weight;
        System.out.println("С тремя параметрами");
    }
    public Phone(String number, String model){
        this();
        this.number = number;
        this.model = model;
        System.out.println("С двумя параметрами");
    }
    public Phone(){
        System.out.println("Без параметров");
    }
    public String getNumber(){
        return number;
    }
    public void receiveCall(String name,String number){
        System.out.println("Звонит "+name);
    }
    static void sendMessage(String... array){
        for (String a : array){
            System.out.println("Вы написали номеру "+a);
        }
    }
}
