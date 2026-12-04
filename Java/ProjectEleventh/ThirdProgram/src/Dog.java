public class Dog extends Animal{
    public String food;
    public String location;

    public void makeNoise(){
        System.out.println("Собачка начала гавкать");
    }
    public void eat(){
        System.out.println("Собачка кушает корм");
    }
    public void sleep(){
        System.out.println("Собачка сопит");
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
