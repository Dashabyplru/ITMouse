public class Horse extends Animal{
    public String food;
    public String location;

    public void makeNoise(){
        System.out.println("Жеребенок начал ржать");
    }
    public void eat(){
        System.out.println("Жеребенок кушает сено");
    }
    public void sleep(){
        System.out.println("Жеребенок спит");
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

