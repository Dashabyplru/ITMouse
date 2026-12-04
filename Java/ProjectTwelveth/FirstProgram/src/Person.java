public class Person {
    private String fullName;
    private int age;
    public void move(){
        System.out.println(this.getFullName() + " говорит");
    }
    public void talk(){
        System.out.println(this.getFullName() + " говорит что ему(ей) "+this.getAge()+" лет");
    }
    Person(){
        System.out.println("Без параметров");
    }
    Person(int age,String fullName){
        System.out.println("С двумя параметрами");
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public int getAge() {
        return age;
    }
    public String getFullName(){
        return fullName;
    }

}
