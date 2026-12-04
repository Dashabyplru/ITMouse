public class Animal {
    public String food;
    public String location;
    public void makeNoise(){
        System.out.println("$");
    }
    public void eat(){
        System.out.println("1");
    }
    public void sleep(){
        System.out.println("3");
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
