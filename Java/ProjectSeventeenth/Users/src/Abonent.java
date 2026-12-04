public class Abonent {
    private long id;
    private String name;
    private String tariffPlan;

    private PhoneNumber phoneNumber;

    public Abonent(long id,String name,String tariffPlan){
        this.id = id;
        this.name = name;
        this.tariffPlan = tariffPlan;
    }
    public void obtainPhoneNumber(int countryCode,int netCode){
        phoneNumber = new PhoneNumber();
        phoneNumber.setCountryCode(countryCode);
        phoneNumber.setNetCode(netCode);
        phoneNumber.GenerateNumber();
        System.out.println(phoneNumber.getNumber());
    }

    public class PhoneNumber{
       private int countryCode;
       private int netCode;
        private int number;


        public int GenerateNumber() {
            int max = 999999;
            int min = 100000;
            number = (int)(Math.random()*(max-min));
            return number;
        }
        public int NetCode(){
            int max = 99;
            int min  = 10;
            int netCode = (int)(Math.random()*(max-min));
            return netCode;
        }

        public int CountryCode(){
            int max = 1000;
            int min  = 100;
            int countryCode = (int)(Math.random()*(max-min));
            return countryCode;
        }
        public void setCountryCode(int countryCode) {
            this.countryCode = countryCode;
        }

        public void setNetCode(int netCode) {
            this.netCode = netCode;
        }

        public String getNumber() {
            return "+" +phoneNumber.countryCode+""+phoneNumber.netCode+""+phoneNumber.GenerateNumber();
        }

        public int getNetCode() {
            return netCode;
        }

        public int getCountryCode() {
            return countryCode;
        }

    }
    public static void main(String[] args){
        Abonent abonent = new Abonent(332345,"Peter","Super20");
        abonent.obtainPhoneNumber(345,56);
        //System.out.println(abonent.id);
        //System.out.println(abonent.tariffPlan);
        //System.out.println(abonent.name);
        //System.out.println(abonent.phoneNumber.getNumber());
    }
}
