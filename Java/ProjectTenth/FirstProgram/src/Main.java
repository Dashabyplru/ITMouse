public class Main {
    public static void main(String[] args){
        Product p = new Product( "milk",2,8);
        Product d = new Product("bread",1,9);
        Product e = new Product("bread",1,9);
        Category category = new Category("Bill",new Product[]{p});
        Category category1 = new Category("Alex", new Product[]{d});
       // Basket user = new User("Bill2357","1234567Bb",new Product[]{e});
    }
}
