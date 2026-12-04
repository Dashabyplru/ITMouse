public class Drum implements Instruments{
    //барабан
    private int size;
    public Drum(int size){
        this.size = size;
    }
    public int getSize(){
        return size;
    }

    @Override
    public void play() {
        System.out.println("Играет барабан с размером: "+size);
    }
}
