public class Test {
    public static void main(String[] args){
        Dog dog = new Dog();
        Cat cat = new Cat();
        Horse horse = new Horse();
        dog.setLocation("будке");
        dog.setFood("Корм");
        // dog.makeNoise();
       // dog.sleep();
       // dog.eat();

        cat.setLocation("домике");
        cat.setFood("рыбку");
        //cat.makeNoise();
        //cat.sleep();
       // cat.eat();

        horse.setFood("сено");
        horse.setLocation("загоне");
        //horse.makeNoise();
        //horse.sleep();
        //horse.eat();
        Animal[] animals = new Animal []{dog,cat,horse};
        Vet vet = new Vet();
        for (Animal animal : animals){
            vet.treatAnimal(animal);
        }
    }
}
