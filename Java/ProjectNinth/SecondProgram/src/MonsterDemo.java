public class MonsterDemo {
    public static void main(String[] args){
    Monster monster = new Monster("blue","green","brown");
    Monster monster1 = new Monster("green","brown");
    Monster monster2 = new Monster("brown");
    Monster monster3 = new Monster();
    monster.voice();
      monster.voice(5);
      monster.voice(4,"Ррh");
}
}
