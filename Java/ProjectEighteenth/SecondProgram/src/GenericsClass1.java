import java.io.Serializable;

public class GenericsClass1 < T extends Comparable,V extends Animal & Serializable ,K extends Number > {

    private T obT;
    private V obV;
    private K obK;

    public GenericsClass1(T s, V s1, K i) {
        this.obK = i;
        this.obT = s;
        this.obV = s1;
    }

    public void showTypes(){
        System.out.println(obV.getClass().getName());
        System.out.println(obT.getClass().getName());
        System.out.println(obK.getClass().getName());
    }
    public static void main(String[] args){
        Animal animal = new Animal();
        GenericsClass1 <String,Animal,Integer> genericsClass1 = new GenericsClass1("String",animal,123);
        genericsClass1.showTypes();
    }
}
