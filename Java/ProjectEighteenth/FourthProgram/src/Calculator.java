public class Calculator{

    public static <T,V> double sum(T num_1, V num_2){
        return Double.parseDouble(num_2.toString()) + Double.parseDouble(num_1.toString());
    }
    public static <T,V> double divide(T num_1,V num_2){
       return Double.parseDouble(num_2.toString())/Double.parseDouble(num_1.toString());
    }
    public static <T,V> double multiply(T num_1,V num_2){
        return Double.parseDouble(num_2.toString())*Double.parseDouble(num_1.toString());
    }
    public static void main(String[] args){
        System.out.println(subtraction(9,4.5));
        System.out.println(multiply(9,4.5));
        System.out.println(sum(9,4.5));
        System.out.println(divide(9,4.5));
    }

    private static <T,V> double subtraction( T num_1, V num_2) {
        return Double.parseDouble(num_2.toString()) - Double.parseDouble(num_1.toString());
    }
}
