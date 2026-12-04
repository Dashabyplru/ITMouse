public class demo {
    public static void main(String[] args){
        Circle circle = new Circle();
        circle.setName("круга");
        circle.setR(5);
        System.out.println("Площадь "+circle.getName()+" = "+circle.getArea());
        Triangle triangle = new Triangle();
        triangle.setName("треугольника");
        triangle.setF(10,6,8);
        System.out.println("Площадь "+triangle.getName()+" = "+triangle.getArea());
        Rectangle rectangle = new Rectangle();
        rectangle.setName("прямоугольника");
        rectangle.setF(10,6);
        System.out.println("Площадь "+rectangle.getName()+" = "+rectangle.getArea());
    }
}
