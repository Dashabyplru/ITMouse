public interface Cookable {
    void cook(String str);

}

class Food{
    public static void main(String[] args) {
        Food food = new Food();
        food.prepare(new Cookable() {
            @Override
            public void cook(String str) {
                System.out.println("Ghbujnjdbkb "+str);
            }
        },"  !!");
    }
    void prepare(Cookable c, String str){
        c.cook(str);
          }
}


