public class Wine {
    private String name;
    private String trademark;
    private String country;
    private String date;

    public String getName() {
        return name;
    }

    public String getTrademark() {
        return trademark;
    }

    public String getCountry() {
        return country;
    }

    public String getDate() {
        return date;
    }

    public void setName(String s) {
        name = s;
    }

    public void setTrademark(String a) {
        trademark = a;
    }

    public void setCountry(String b) {
        country = b;
    }

    public void setDate(String g) {
        date = g;
    }

    public void describe(Wine one) {
        System.out.println("Вино "+one.getName()+", произведенное в "+one.getCountry()+", с датой производства "+one.getDate()
                +", можно купить в "+one.getTrademark());
    }
}

