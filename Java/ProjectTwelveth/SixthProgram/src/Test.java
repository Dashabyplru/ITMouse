public class Test {
    public static void main(String[] args){
        TShirt tShirt = new TShirt(32,15,"белую");
        Pants pants = new Pants(42,45,"голубую");
        Skirt skirt = new Skirt(36,25,"черную");
        Tie tie = new Tie(22,5 ,"фиолетовый");
        Clothes[] clothes = new Clothes[]{tie,tShirt,pants,skirt};
        Atelier atelier = new Atelier();
        atelier.putOnClothesBoys(clothes);
        atelier.putOnClothesGirls(clothes);
    }
}
