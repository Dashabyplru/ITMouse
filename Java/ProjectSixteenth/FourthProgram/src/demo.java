import java.io.*;
import java.util.Scanner;

public class demo {
    static Scanner scanner = new Scanner(System.in);
    static String text;
    public static void main(String[]args){
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter((new FileWriter("demo.txt")))){
            while(!(text = br.readLine()).equals("ESC")){
                bw.write(text+"\n");
            }
        }
        catch (IOException ex){
            System.out.println(ex.getMessage());
        }

    }
}
