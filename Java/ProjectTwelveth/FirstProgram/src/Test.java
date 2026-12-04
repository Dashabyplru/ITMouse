public class Test {
    public static void main(String[] args){
        //Person person = new Person();
        Person person = new Person(34,"David");
        person.setAge(45);
        person.setFullName("Наталья");
        person.move();
        person.talk();
    }
}
