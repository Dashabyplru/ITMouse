public enum Size {
    XXS(32){@Override
    public void getDescription(){
        System.out.println("Детский размер");
    }},XS(34){@Override
    public void getDescription(){
        System.out.println("Взрослый размер");
    }},S(36){@Override
    public void getDescription(){
        System.out.println("Взрослый размер");
    }},M(38){@Override
    public void getDescription(){
        System.out.println("Взрослый размер");
    }},L(40){@Override
    public void getDescription(){
        System.out.println("Взрослый размер");
    }};
    private int size;
    Size(int size){
        this.size = size;
    }
    public int getSize(){
        return size;
    }
    public void getDescription(){}
}
