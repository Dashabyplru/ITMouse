public class demo {
    public static void main(String[] args){
        MinMax<String> minMax = new MinMax<>();
        String[] array = {"37","43","78","23","45","91","87"};
        minMax.setArray(array);
        minMax.max();
        minMax.min();
    }
}
