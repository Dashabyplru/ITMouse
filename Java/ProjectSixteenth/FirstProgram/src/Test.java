import java.io.File;
import java.io.IOException;

public class Test {
    public static void main(String[]args) throws IOException {
        File demo = new File("FirstProgram.txt");
        demo.createNewFile();
        System.out.println(demo.getName());
        System.out.println(demo.getParent());
        System.out.println(demo.length());
        System.out.println(demo.isDirectory());
        System.out.println(demo.getAbsolutePath());
        System.out.println(demo.exists());
        System.out.println(demo.isFile());
        System.out.println(demo.lastModified());
            }

}
