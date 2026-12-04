public class Tie extends Clothes implements BoysClothes{
    Tie(int size, int cost, String color) {
        super(size, cost, color);
    }

    public void putOnClothesBoys(){
        System.out.println("Мужчина надел галстук "+color+" цвета, стоимостью "+cost+" и размером "+size);
    }
}
