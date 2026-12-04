import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Person {
    public String age;
    public String name;
    public String height;

    public void printInfo(String path,Person person) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(path));
        writer.write((person.getAge()) + " ");
        writer.write((person.getHeight()) + " ");
        writer.write((person.getName()) + " ");
        writer.write("\n");
        writer.flush();
        writer.close();

    }

    public Person(String age, String name, String height) {
        this.age = age;
        this.name = name;
        this.height = height;
    }
    public String getAge(){
        return age;
    }
    public String getHeight(){
        return height;
    }
    public String getName(){
        return name;
    }


}
