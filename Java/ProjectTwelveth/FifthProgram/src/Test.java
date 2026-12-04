public class Test {
    public static void main(String[] args){
        Guitar guitar = new Guitar(6);
        Pipe pipe = new Pipe(10);
        Drum drum = new Drum(25);
        Instruments[] instruments = new Instruments[]{guitar,pipe,drum};
        for(Instruments f : instruments){
            f.play();
        }
    }
}
