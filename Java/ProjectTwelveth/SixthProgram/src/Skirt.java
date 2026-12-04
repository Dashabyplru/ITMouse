public class Skirt extends Clothes implements GirlsClothes{
    Skirt(int size, int cost, String color) {
        super(size, cost, color);
    }

    public void putOnClothesGirls(){
        System.out.println("Женщина надела юбку "+color+" цвета, стоимостью "+cost+" и размером "+size);
    }
}
