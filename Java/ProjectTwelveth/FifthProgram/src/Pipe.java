public class Pipe implements Instruments{
    //труба
    private int d;
    public Pipe(int d){
        this.d = d;
    }
    public int getD() {
        return d;
    }
    @Override
    public void play() {
        System.out.println("Играет труба с диаметром: "+d);
    }


}
