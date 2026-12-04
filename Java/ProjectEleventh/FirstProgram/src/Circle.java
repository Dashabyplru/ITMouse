public class Circle extends Figure{
    public int r;
    public String name;
    int getArea(){
       int S = 3 * r * r;
       return S;
    }
    String getName(){
        return name;
    }
    public void setR(int r){
        this.r = r;
    }
    public void setName(String name){
        this.name = name;
    }
}
