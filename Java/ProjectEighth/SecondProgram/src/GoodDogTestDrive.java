class GoodDogTestDrive {
    public static void main(String[] args){
        GoodDog[] pets;
        pets = new GoodDog[5];
        for(int i = 0;i< pets.length;i++){
            GoodDog p = new GoodDog();
            pets[i] = p;
            pets[i].setName("Dog"+(i+1));
            pets[i].setSize((int)(Math.random()*60));
        }
            for (GoodDog dog: pets) {
                System.out.println("Собака "+dog.getName()+" с размером "+dog.getSize()+" сказала ");
                dog.bark();
        }
    }
}
