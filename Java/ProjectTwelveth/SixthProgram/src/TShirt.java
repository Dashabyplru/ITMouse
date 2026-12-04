public class TShirt extends Clothes implements BoysClothes,GirlsClothes{
    TShirt(int size, int cost, String color) {
        super(size, cost, color);
    }

    public void putOnClothesBoys(){
        System.out.println("Мужчина надел майку "+color+" цвета, стоимостью "+cost+" и размером "+size);
    }
    public void putOnClothesGirls(){
        System.out.println("Женщина надела майку "+color+" цвета, стоимостью "+cost+" и размером "+size);
    }
}
