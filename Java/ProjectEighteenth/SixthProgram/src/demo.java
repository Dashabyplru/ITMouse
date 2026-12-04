import java.util.Comparator;
import java.util.TreeSet;

public class demo {
    public static void main(String[] args){
        Comparator<Animal> animalComparator
                = new AnimalNameComparator().thenComparing(new AnimalAgeComparator());
        TreeSet<Animal> animals = new TreeSet(animalComparator);
        animals.add(new Animal("Bill",2));
        animals.add(new Animal("Alex",1));
        animals.add(new Animal("Vanya",5));
        animals.add(new Animal("Dmitry",3));
        animals.add(new Animal("Bill",4));
        for(Animal e : animals){
            System.out.println(e.getName()+" "+e.getAge());
        }
    }
}
