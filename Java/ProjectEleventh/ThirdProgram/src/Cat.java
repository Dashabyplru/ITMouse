public class Cat extends Animal{
    public String food;
    public String location;

    public void makeNoise(){
        System.out.println("Кошечка начала мяукать");
    }
    public void eat(){
        System.out.println("Кошечка кушает рыбку");
    }
    public void sleep(){
        System.out.println("Кошечка спит");
    }
    public void setFood(String food){
        this.food = food;
    }
    public void setLocation(String location){
        this.location = location;
    }
    public String getFood(){
        return food;
    }
    public String getLocation(){
        return location;
    }
}
