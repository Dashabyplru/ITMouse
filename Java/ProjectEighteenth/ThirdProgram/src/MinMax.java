public class MinMax<T extends Comparable> {

    private T[] array;

    public T min() {
        T minins = array[0];
        for (T p : array) {
            if (p.compareTo(minins) < 0) {
                minins = p;
            }
        }
        System.out.println(minins);
        return minins;
    }


    public T max() {
        T maxsis = array[0];
        for (T p : array) {
            if (p.compareTo(maxsis) > 0) {
                maxsis = p;
            }
        }
        System.out.println(maxsis);
        return maxsis;
    }

    public void setArray(String[] array) {
        this.array = (T[]) array;
    }
}
