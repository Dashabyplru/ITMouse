public class Monster {
    String eyes;
    String legs;
    String arms;
    public Monster(String eyes, String legs,String arms){
        this(arms,legs);
        this.eyes = eyes;
        System.out.println("С тремя параметрами");
    }
    public Monster(String legs,String arms){
        this(arms);
        this.legs = legs;
        System.out.println("С двумя параметрами");
    }
    public Monster(String arms){
        this();
        this.arms = arms;
        System.out.println("С одним параметром");
    }
    public Monster(){
        System.out.println("Пустой");
    }
    void voice(){
        System.out.println("Голос");
    }
    void voice(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println("Голос");
        }
    }
    void voice(int n,String word) {
        for (int i = 0; i < n; i++) {
            System.out.println(word);
        }
    }

}
