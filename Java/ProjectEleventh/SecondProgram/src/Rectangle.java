public class Rectangle extends Shape{
    public int x;
    public int y;


    String draw() {
        System.out.println("Прямоугольник расположен на координатах "+x+" "+y);
        return null;
    }
    public void setF(int x,int y){
        this.x = x;
        this.y = y;
    }
}
