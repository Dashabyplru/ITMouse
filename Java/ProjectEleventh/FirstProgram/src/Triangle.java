public class Triangle extends Figure{
    int a;
    int b;
    int c;
    String name;
    int getArea(){
        int p = (a+b+c)/2;
        int S =(int) Math.sqrt(p*(p-a)*(p-b)*(p-c));
        return S;
    }
    String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setF(int a,int b,int c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
}
