import java.util.Scanner;
public class Dog {
    int size;
    String name;
    void bark(){
        if(size <= 40){
            System.out.println("Тяф! Тяф!");
        }
        else{
            System.out.println("Гав! Гав!");
        }
    }
}
class DogTestDrive {
    public static void main(String[] args) {
        //Dog d = new Dog();
        //d.size = 43;
        //d.bark();
        doggy();
    }

    static void doggy() {
        String[] b = {"Sam", "Billy", "Alex", "Vlad", "Nolik", "Bob", "Max", "Yaroslav", "Mark", "Daniil"};
        Dog[] dogs = new Dog[10];
        for (int i = 0; i < dogs.length; i++) {
            Dog dog = new Dog();
            dog.name = b[i];
            dogs[i] = dog;
            //System.out.println("Имя dog"+i+" = " + dog.name);
        }
        for (int h = 0; h < dogs.length; h++) {
            System.out.println(dogs[h].name);
        }
    }
}