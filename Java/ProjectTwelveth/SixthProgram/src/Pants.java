public class Pants extends Clothes implements BoysClothes,GirlsClothes{
    Pants(int size, int cost, String color) {
        super(size, cost, color);
    }

    public void putOnClothesBoys(){
        System.out.println("Мужчина надел штаны "+color+" цвета, стоимостью "+cost+" и размером "+size);
    }
    public void putOnClothesGirls(){
        System.out.println("Женщина надела штаны "+color+" цвета, стоимостью "+cost+" и размером "+size);
    }
}
