 class GoodDog {
    private int size;
    private String name;
    public int getSize(){
        return size;
    }
    public void setSize(int s){
        size = s;
    }
     public String getName(){
         return name;
     }
     public void setName(String f){
         name = f;
     }
     void bark(){
        if(size > 60){
            System.out.println("Гав!");
        }
         else if(size > 14){
             System.out.println("Вуф!");
         }
         else{
             System.out.println("Тяф!");
        }
     }
}
