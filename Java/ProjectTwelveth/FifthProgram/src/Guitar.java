public class Guitar implements Instruments{
    private int numberOfStrings;
    public Guitar(int c){
        this.numberOfStrings = c;
    }
    public int getNumberOfStrings(){
        return numberOfStrings;
    }
    @Override
    public void play() {
        System.out.println("Играет гитара с количеством струн: "+numberOfStrings);
    }
}
