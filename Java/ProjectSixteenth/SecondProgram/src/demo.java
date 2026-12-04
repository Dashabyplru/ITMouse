import java.io.File;
import java.io.IOException;

public class demo {
    public static void main(String[]args) throws IOException {
        File f = new File("text.txt");
        f.createNewFile();
        if(f.exists() == true){
            System.out.println("Файл/каталог существует");
        }

        if(f.exists() == false){
            System.out.println("Файл/каталог не существует");
        }

        if (f.isDirectory() == true) {
            System.out.println("По указанному пути находится каталог");
        }


        if(f.isFile() == true){
            System.out.println("По указанному пути находится файл");
        }

        if(f.isHidden() == true){
            System.out.println("Каталог/файл является скрытым");
        }
    }
}
