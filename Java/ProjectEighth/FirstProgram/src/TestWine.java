public class TestWine {
    public static void main(String[] args) {
        Wine one = new Wine();
        one.setName("Martini Prosecco");
        one.setCountry("Italy");
        one.setDate("25.08.2021");
        one.setTrademark("Helena Valery");
        one.describe(one);
    }
}
