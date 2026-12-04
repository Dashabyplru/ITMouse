public enum Year {
    Summer(25){@Override
    public void getDescription(){
        System.out.println("Теплое время года");
    }},Autumn(15){@Override
    public void getDescription(){
        System.out.println("Холодное время года");
    }},Spring(20){@Override
    public void getDescription(){
        System.out.println("Холодное время года");
    }},Winter(-15){@Override
    public void getDescription(){
        System.out.println("Холодное время года");
    }};
    private int t;
    Year(int t){
        this.t = t;
    }
    public int getT(){
        return t;
    }

    public void getDescription(){}
}
