public class Reader {
    private String fullName;
    private int number;
    private String facultet;
    private String numb;
    private String date;

    public void setFullName(String fullName){
        this.fullName = fullName;
    }
    public String getFullName(){
        return fullName;
    }
    public void takeBook(int num){
        System.out.println(this.getFullName()+"взял книги :"+num);
    }
    public void takeBook(String... a){
        for(String b : a) {
            System.out.println(this.getFullName() + "взял книги :" + b);
        }
    }


    public void returnBook(int num){
        System.out.println(this.getFullName()+"вернул книги :"+num);
    }
    public void returnBook(String... a){
        for(String b : a) {
            System.out.println(this.getFullName() + "вернул книги :" + b);
        }
    }

}
