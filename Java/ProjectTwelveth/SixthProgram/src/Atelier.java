public class Atelier {
    public void putOnClothesBoys(Clothes[] clothes) {
        for (Clothes a : clothes) {
            if (a instanceof BoysClothes) {
                ((BoysClothes) a).putOnClothesBoys();
            }

        }
    }

    public void putOnClothesGirls(Clothes[] clothes) {
        for (Clothes a : clothes) {
            if (a instanceof GirlsClothes) {
                ((GirlsClothes) a).putOnClothesGirls();
            }

        }
    }
}
