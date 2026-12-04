public class GenericsClass <T,V,K>{
    private T obT;
    private V obV;
    private K obK;

    public GenericsClass(T string, V i, K v) {
        this.obT = string;
        this.obK = v;
        this.obV = i;
    }

    public K getObK() {
        return obK;
    }

    public T getObT() {
        return obT;
    }

    public V getObV() {
        return obV;
    }

    public void setObK(K obK) {
        this.obK = obK;
    }

    public void setObT(T obT) {
        this.obT = obT;
    }

    public void setObV(V obV) {
        this.obV = obV;
    }

    public void showTypes(){
        System.out.println(obV.getClass().getName());
        System.out.println(obT.getClass().getName());
        System.out.println(obK.getClass().getName());
    }

    public static void main(String[] args){
        GenericsClass<String,Integer,Double> genericsClass = new GenericsClass<>("String",123,12.9);
        genericsClass.showTypes();
    }
}
