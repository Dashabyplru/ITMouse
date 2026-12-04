public class Rectangle extends Figure {
    int a;
    int b;
    String name;
    int getArea(){
        int S = a*b;
        return S;
    }
    String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setF(int a,int b){
        this.a = a;
        this.b = b;
    }
}
